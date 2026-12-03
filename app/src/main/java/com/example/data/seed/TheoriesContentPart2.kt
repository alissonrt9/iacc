package com.example.data.seed

import com.example.data.model.TheoryCluster
import com.example.data.model.TheoryContent

internal val theoriesPart2 = listOf(
    TheoryContent(
        id = 11,
        title = "Teoria da Divulgação (Disclosure Theory)",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Verrecchia (1983, 2001); Dye (1985)",
        executiveSummary = "Estuda os incentivos, os limites e os efeitos econômicos da evidenciação de informações financeiras e não financeiras, tanto obrigatória quanto voluntária.",
        coreIdea = "O gestor pondera os benefícios de divulgar (redução da assimetria informacional, maior liquidez e menor custo de capital) contra os custos da divulgação (custos de preparação, risco de litígio e custos proprietários — revelar estratégias a concorrentes).",
        accountingApplication = "Explica o nível de transparência das companhias abertas, o conteúdo de formulários de referência, fatos relevantes, projeções (guidance) e divulgação por segmentos operacionais.",
        practicalExample = "Uma empresa de varejo divulga voluntariamente suas metas de expansão para atrair investidores, mas omite a margem detalhada de um novo produto para não ajudar concorrentes diretos (custo proprietário).",
        keyConcepts = listOf("Divulgação voluntária", "Custos proprietários", "Custo de capital", "Transparência corporativa")
    ),
    TheoryContent(
        id = 12,
        title = "Teoria Crítica e abordagens político-econômicas da Contabilidade",
        cluster = TheoryCluster.CRITICAL_EVOLUTIONARY,
        authorsAndYear = "Tinker (1980); Cooper & Sherer (1984); Hopper et al.",
        executiveSummary = "Rejeita a visão de que a Contabilidade é uma técnica neutra e objetiva, analisando como ela reflete e legitima relações de poder, ideologia e conflitos distributivos na sociedade.",
        coreIdea = "Inspirada na Escola de Frankfurt, no marxismo e na economia política, questiona a favor de quem os números contábeis são construídos. Argumenta que conceitos como 'lucro' e 'eficiência' privilegiam o capital em detrimento de trabalhadores e comunidades.",
        accountingApplication = "Investiga o papel da contabilidade em privatizações, crises financeiras, precarização do trabalho, regulação estatal e distribuição desigual da riqueza registrada nas demonstrações.",
        practicalExample = "Ao tratar salários exclusivamente como 'custo' a ser comprimido para maximizar o lucro, o modelo contábil tradicional naturaliza decisões de demissão em prol do retorno ao acionista.",
        keyConcepts = listOf("Não neutralidade", "Poder e ideologia", "Conflito distributivo", "Economia política")
    ),
    TheoryContent(
        id = 13,
        title = "Teoria dos Custos de Transação",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Ronald Coase (1937); Oliver Williamson (1975, 1985)",
        executiveSummary = "Explica por que as empresas existem e como escolhem suas fronteiras (produzir internamente ou contratar no mercado) a partir dos custos de negociar, redigir e fazer cumprir contratos.",
        coreIdea = "Transações envolvem custos ex-ante (busca e negociação) e ex-post (monitoramento e disputas), agravados por racionalidade limitada e oportunismo. A escolha da estrutura de governança depende da especificidade dos ativos, frequência e incerteza.",
        accountingApplication = "Fundamenta decisões de terceirização (outsourcing), verticalização, preços de transferência entre unidades, contabilidade interorganizacional e auditoria de contratos de longo prazo.",
        practicalExample = "Uma montadora decide fabricar internamente um motor exclusivo (alta especificidade de ativo) em vez de comprá-lo no mercado aberto, exigindo controles contábeis de custos integrados.",
        keyConcepts = listOf("Fazer ou comprar", "Especificidade de ativos", "Oportunismo", "Custos ex-ante e ex-post")
    ),
    TheoryContent(
        id = 14,
        title = "Teoria da Dependência de Recursos",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        authorsAndYear = "Pfeffer & Salancik (1978)",
        executiveSummary = "Enfatiza que nenhuma organização é autossuficiente: para sobreviver, ela precisa obter recursos críticos (capital, matéria-prima, talentos, licenças) controlados por atores externos.",
        coreIdea = "Quem controla recursos escassos e vitais exerce poder sobre a organização. Para reduzir vulnerabilidade e incerteza, empresas adotam estratégias como fusões, alianças, conselhos interligados (board interlocking) e transparência seletiva.",
        accountingApplication = "Explica mudanças nas práticas de relato e governança exigidas por grandes financiadores (como bancos de fomento ou fundos internacionais) e o papel estratégico da informação contábil na captação de recursos.",
        practicalExample = "Uma empresa exportadora adota auditoria internacional e relatórios de pegada de carbono porque seus principais compradores europeus e bancos financiadores condicionam contratos a essas exigências.",
        keyConcepts = listOf("Recursos críticos externos", "Poder e dependência", "Redução de incerteza", "Alianças e governança")
    ),
    TheoryContent(
        id = 15,
        title = "Teoria Comportamental",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        authorsAndYear = "Herbert Simon (1955); Cyert & March (1963); Kahneman & Tversky",
        executiveSummary = "Substitui o pressuposto de racionalidade econômica perfeita pelo conceito de racionalidade limitada, investigando como aspectos cognitivos e psicológicos moldam decisões reais.",
        coreIdea = "Tomadores de decisão possuem tempo, atenção e capacidade computacional limitados, buscando soluções satisfatórias (satisficing) em vez de ótimas. Heurísticas e vieses (ancoragem, excesso de confiança, aversão à perda) afetam julgamentos.",
        accountingApplication = "Origina a Pesquisa Contábil Comportamental (Behavioral Accounting Research), analisando como auditores avaliam riscos, como gestores reagem a metas orçamentárias e como investidores interpretam notas explicativas.",
        practicalExample = "Um auditor pode sofrer viés de ancoragem ao basear sua estimativa de risco atual excessivamente nos números e pareceres do exercício anterior, ignorando sinais recentes de deterioração.",
        keyConcepts = listOf("Racionalidade limitada", "Satisficing", "Heurísticas e vieses", "Julgamento em auditoria")
    ),
    TheoryContent(
        id = 16,
        title = "Teoria da Cultura Organizacional",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        authorsAndYear = "Edgar Schein (1985); Hofstede (1980); Sidney Gray (1988)",
        executiveSummary = "Examina como valores compartilhados, crenças, rituais e pressupostos profundos influenciam o comportamento interno e a forma como a contabilidade é praticada e interpretada.",
        coreIdea = "Schein estrutura a cultura em três níveis: artefatos visíveis, valores declarados e pressupostos básicos inconscientes. Na esfera contábil internacional, Gray (1988) associou valores culturais de Hofstede a valores contábeis: profissionalismo, uniformidade, conservadorismo e sigilo.",
        accountingApplication = "Ajuda a compreender resistências à implantação de novos ERPs, diferenças na aplicação de julgamento profissional entre países sob as mesmas IFRS e o clima ético contra fraudes.",
        practicalExample = "Em culturas com alta aversão à incerteza e preferência por sigilo, gestores tendem a adotar mensurações mais conservadoras e divulgar menos detalhes voluntários em notas explicativas.",
        keyConcepts = listOf("Níveis de Schein", "Valores contábeis de Gray", "Conservadorismo e sigilo", "Clima ético e controle")
    ),
    TheoryContent(
        id = 17,
        title = "Teoria da Riqueza dos Acionistas",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Milton Friedman (1970); Alfred Rappaport (1986)",
        executiveSummary = "Defende que o objetivo primordial da firma privada é maximizar o valor econômico de longo prazo pertencente aos seus acionistas ou proprietários.",
        coreIdea = "Como os acionistas são os detentores do direito residual (recebem após salários, impostos, fornecedores e juros), maximizar seu retorno exige eficiência alocativa. Critica-se o foco excessivo no lucro contábil de curto prazo em detrimento da geração de caixa.",
        accountingApplication = "Impulsionou a criação de métricas baseadas em valor econômico, como Valor Econômico Agregado (EVA), Fluxo de Caixa Descontado (DCF), Retorno Total ao Acionista (TSR) e análise de criação de valor.",
        practicalExample = "A diretoria avalia um novo projeto de investimento não apenas pelo lucro contábil imediato, mas verificando se o retorno supera o custo de oportunidade do capital investido (EVA positivo).",
        keyConcepts = listOf("Maximização de valor", "Direito residual", "EVA e Fluxo de Caixa", "Custo de oportunidade")
    ),
    TheoryContent(
        id = 18,
        title = "Teoria da Contabilidade Social e Ambiental",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        authorsAndYear = "Gray, Owen & Adams (1996); Elkington (Triple Bottom Line)",
        executiveSummary = "Propõe o reconhecimento, mensuração e evidenciação dos impactos sociais e ambientais das organizações, superando a visão centrada apenas no desempenho financeiro.",
        coreIdea = "Internaliza externalidades positivas e negativas geradas pela empresa com base no tripé da sustentabilidade (Triple Bottom Line: econômico, social e ambiental) e no conceito ampliado de accountability.",
        accountingApplication = "Materializa-se no Balanço Social, Demonstração do Valor Adicionado (DVA), Relatos de Sustentabilidade (GRI / IFRS S1 e S2), Relato Integrado, créditos de carbono e provisões/passivos ambientais.",
        practicalExample = "Uma indústria química contabiliza provisão para recuperação de área degradada e publica relatório segundo normas IFRS S1/S2 detalhando emissões de gases de efeito estufa e metas de transição.",
        keyConcepts = listOf("Triple Bottom Line", "Externalidades", "IFRS S1 / S2 e GRI", "Passivos ambientais")
    ),
    TheoryContent(
        id = 19,
        title = "Teoria Evolucionária",
        cluster = TheoryCluster.CRITICAL_EVOLUTIONARY,
        authorsAndYear = "Nelson & Winter (1982)",
        executiveSummary = "Compara a dinâmica das organizações e das práticas contábeis à evolução biológica: empresas operam por rotinas que passam por processos de variação, seleção e retenção ao longo do tempo.",
        coreIdea = "Em vez de maximização instantânea e perfeita, firmas acumulam conhecimento tácito em 'rotinas organizacionais' (análogas a genes). Mudanças ambientais e competitivas selecionam as rotinas mais adaptadas, explicando trajetórias históricas (path dependence).",
        accountingApplication = "Explica por que práticas contábeis tradicionais resistem a reformas bruscas, como os sistemas de controle gerencial evoluem de forma incremental e como inovações (como IA e XBRL) difundem-se gradualmente.",
        practicalExample = "Um escritório contábil não abandona de uma só vez seus processos antigos; ele testa novas rotinas de conciliação automatizada, retém as que reduzem erros e adapta sua equipe passo a passo.",
        keyConcepts = listOf("Rotinas como genes", "Variação e seleção", "Path dependence", "Aprendizagem incremental")
    )
)
