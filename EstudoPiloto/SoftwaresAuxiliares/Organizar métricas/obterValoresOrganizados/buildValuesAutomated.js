// --------------------------------------------------------
// GERA RESULTADO PARA GRÁFICOS — TODAS AS PASTAS/IAGs
// --------------------------------------------------------
const fs = require('fs');
const path = require('path');
const { parse } = require('csv-parse/sync');

// ─────────────────────────────────────────────
// Configurações
// ─────────────────────────────────────────────
const BASE_PATH = 'C:\\Users\\Samyris\\Documents\\CEFET\\TCCII\\EstudoPiloto';

const PASTAS = [
    "ESTOQUE",
    "GERENCIADORPROJETOS",
    "RESTAURANTE",
    "RPG",
    "BANCO",
    "BIBLIOTECA",
    "ESTACIONAMENTO",
    "FINANCAS",
];

const IAGS = [
    'AWSCodeWhisperer',
    'ChatGpt',
    'Gemini',
    'GeminiPlus',
    'ClaudeSonnet',
    'DeepSeek',
    'GitHubCopilot',
];

// ─────────────────────────────────────────────
// Tabelas de referência
// ─────────────────────────────────────────────
const ref = {
    assignmentsQty:         { bom: 5,      ruim: 21     },
    cbo:                    { bom: 10,     ruim: 22     },
    dit:                    { bom: 2,      ruim: 3      },
    fanin:                  { bom: 2,      ruim: 7      },
    fanout:                 { bom: 7,      ruim: 15     },
    finalFieldsQty:         { bom: 1,      ruim: 3      },
    loc:                    { bom: 36,     ruim: 114    },
    maxNestedBlocksQty:     { bom: 1,      ruim: 3      },
    modifiers:              { bom: 2,      ruim: 17     },
    nosi:                   { bom: 2,      ruim: 9      },
    numbersQty:             { bom: 1,      ruim: 8      },
    privateFieldsQty:       { bom: 1,      ruim: 4      },
    publicMethodsQty:       { bom: 3,      ruim: 9      },
    returnQty:              { bom: 2,      ruim: 8      },
    rfc:                    { bom: 9,      ruim: 29     },
    stringLiteralsQty:      { bom: 3,      ruim: 15     },
    totalFieldsQty:         { bom: 2,      ruim: 5      },
    totalMethodsQty:        { bom: 5,      ruim: 12     },
    uniqueWordsQty:         { bom: 43,     ruim: 96     },
    variablesQty:           { bom: 5,      ruim: 19     },
    wmc:                    { bom: 7,      ruim: 22     },
    abstractMethodsQty:     { bom: 3,      ruim: 6      },
    anonymousClassesQty:    { bom: 2,      ruim: 5      },
    comparisonsQty:         { bom: 5,      ruim: 13     },
    defaultFieldsQty:       { bom: 3,      ruim: 5      },
    defaultMethodsQty:      { bom: 2,      ruim: 6      },
    finalMethodsQty:        { bom: 3,      ruim: 7      },
    innerClassesQty:        { bom: 2,      ruim: 4      },
    lambdasQty:             { bom: 3,      ruim: 8      },
    logStatementsQty:       { bom: 4,      ruim: 9      },
    loopQty:                { bom: 3,      ruim: 8      },
    mathOperationsQty:      { bom: 4,      ruim: 11     },
    noc:                    { bom: 4,      ruim: 9      },
    parenthesizedExpsQty:   { bom: 3,      ruim: 8      },
    privateMethodsQty:      { bom: 3,      ruim: 6      },
    protectedFieldsQty:     { bom: 2,      ruim: 7      },
    protectedMethodsQty:    { bom: 3,      ruim: 5      },
    publicFieldsQty:        { bom: 2,      ruim: 7      },
    staticFieldsQty:        { bom: 2,      ruim: 6      },
    staticMethodsQty:       { bom: 3,      ruim: 6      },
    synchronizedFieldsQty:  { bom: 0,      ruim: 0      },
    synchronizedMethodsQty: { bom: 3,      ruim: 6      },
    tryCatchQty:            { bom: 2,      ruim: 6      },
    lcc:                    { bom: 1,      ruim: 0.6044 },
    lcom:                   { bom: 0.4,    ruim: 0.7917 },
    tcc:                    { bom: 1,      ruim: 0.4483 },
};

// ─────────────────────────────────────────────
// Grupos de métricas
// ─────────────────────────────────────────────
const grupos = {
    metricas_coesao:     ['lcom', 'tcc', 'lcc'],
    metricas_acoplamento: ['cbo', 'fanin', 'fanout', 'rfc', 'nosi'],
    metricas_tamanho1:   ['wmc', 'loc', 'totalMethodsQty', 'staticMethodsQty', 'publicMethodsQty', 'abstractMethodsQty', 'finalMethodsQty', 'synchronizedMethodsQty'],
    metricas_tamanho2:   ['totalFieldsQty', 'publicFieldsQty', 'finalFieldsQty', 'staticFieldsQty', 'synchronizedFieldsQty', 'anonymousClassesQty', 'innerClassesQty'],
    metricas_tamanho3:   ['numbersQty', 'assignmentsQty', 'stringLiteralsQty', 'variablesQty', 'lambdasQty', 'uniqueWordsQty', 'logStatementsQty', 'modifiers'],
    metricas_tamanho4:   ['returnQty', 'loopQty', 'comparisonsQty', 'tryCatchQty', 'parenthesizedExpsQty', 'mathOperationsQty', 'maxNestedBlocksQty'],
    metricas_ocultacao:  ['privateMethodsQty', 'protectedMethodsQty', 'defaultMethodsQty', 'privateFieldsQty', 'protectedFieldsQty', 'defaultFieldsQty'],
    metricas_heranca:    ['dit', 'noc'],
};

// ─────────────────────────────────────────────
// Funções auxiliares
// ─────────────────────────────────────────────
function classify(metric, value) {
    const refValue = ref[metric];
    if (!refValue) return 'N/A';

    if (metric === 'lcom') {
        if (value < refValue.bom)  return 'Bom';
        if (value < refValue.ruim) return 'Regular';
        return 'Ruim';
    }
    if (metric === 'lcc' || metric === 'tcc') {
        if (value >= refValue.bom)  return 'Bom';
        if (value >= refValue.ruim) return 'Regular';
        return 'Ruim';
    }
    if (value <= refValue.bom)  return 'Bom';
    if (value <= refValue.ruim) return 'Regular';
    return 'Ruim';
}

function processCSV(filePath, outputPath) {
    const content = fs.readFileSync(filePath, 'utf-8');
    const records = parse(content, { columns: true, skip_empty_lines: true });

    const numericColumns = Object.keys(records[0]).filter(field =>
        records.some(r => !isNaN(parseFloat(r[field])) && r[field].trim() !== '')
    );

    let result = {};
    numericColumns.forEach(col => {
        result[col] = { Bom: 0, Regular: 0, Ruim: 0, Total: 0 };
    });

    records.forEach(data => {
        numericColumns.forEach(col => {
            const value = parseFloat(data[col]);
            if (!isNaN(value)) {
                const classificacao = classify(col, value);
                if (classificacao !== 'N/A') {
                    result[col][classificacao]++;
                    result[col].Total++;
                }
            }
        });
    });

    let output = {};
    for (const [grupo, metricas] of Object.entries(grupos)) {
        const dadosGrupo = metricas.map(metrica => {
            if (result[metrica] && result[metrica].Total > 0) {
                const bom     = ((result[metrica].Bom     / result[metrica].Total) * 100).toFixed(1);
                const regular = ((result[metrica].Regular / result[metrica].Total) * 100).toFixed(1);
                const ruim    = ((result[metrica].Ruim    / result[metrica].Total) * 100).toFixed(1);
                return [parseFloat(bom), parseFloat(regular), parseFloat(ruim)];
            }
            return [0, 0, 0];
        });
        output[grupo]                             = metricas;
        output[`dados_${grupo.split('_')[1]}`]    = dadosGrupo;
    }

    let formattedOutput = '';
    for (const [grupo, metricas] of Object.entries(grupos)) {
        const nomeDados = `dados_${grupo.split('_')[1]}`;
        formattedOutput += `${grupo} = ${JSON.stringify(metricas)}\n`;
        formattedOutput += `${nomeDados} = ${JSON.stringify(output[nomeDados])}\n\n`;
    }

    fs.writeFileSync(outputPath, formattedOutput, 'utf-8');
}

// ─────────────────────────────────────────────
// Loop principal
// ─────────────────────────────────────────────
let total    = 0;
let sucesso  = 0;
let pulados  = 0;
const erros  = [];

for (const pasta of PASTAS) {
    for (const iag of IAGS) {
        total++;
        const csvPath    = path.join(BASE_PATH, pasta, 'ResultadosCK', iag, 'class.csv');
        const outputPath = path.join(BASE_PATH, pasta, 'ResultadosCK', iag, 'resultados_formatados.txt');

        process.stdout.write(`[${total}] ${pasta}/${iag} ... `);

        if (!fs.existsSync(csvPath)) {
            console.log(`PULADO (class.csv não encontrado)`);
            pulados++;
            continue;
        }

        try {
            processCSV(csvPath, outputPath);
            console.log(`OK  →  ${outputPath}`);
            sucesso++;
        } catch (err) {
            console.log(`ERRO: ${err.message}`);
            erros.push({ pasta, iag, erro: err.message });
        }
    }
}

// ─────────────────────────────────────────────
// Resumo final
// ─────────────────────────────────────────────
console.log('\n' + '='.repeat(60));
console.log(`Concluído: ${sucesso} OK  |  ${pulados} pulados  |  ${erros.length} erro(s)  |  ${total} total`);
if (erros.length > 0) {
    console.log('\nErros:');
    erros.forEach(e => console.log(`  - ${e.pasta}/${e.iag}: ${e.erro}`));
}