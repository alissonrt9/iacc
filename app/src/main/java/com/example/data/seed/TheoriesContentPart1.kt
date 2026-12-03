package com.example.data.seed

import com.example.data.model.TheoryCluster
import com.example.data.model.TheoryContent

internal val theoriesPart1 = listOf(
    TheoryContent(
        id = 1,
        title = "Teoria Positiva da Contabilidade",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Watts & Zimmerman (1978, 1986)",
        executiveSummary = "Busca explicar e prever como os gestores escolhem práticas contábeis reais, em contraste com as teorias normativas que prescrevem o que a contabilidade deveria fazer.",
        coreIdea = "As escolhas contábeis não são neutras: gestores racionais e autointeressados selecionam métodos contábeis conforme incentivos econômicos ligados a contratos de remuneração, dívida e visibilidade política. Formula três hipóteses clássicas: Plano de Bônus, Grau de Endividamento e Custos Políticos.",
        accountingApplication = "Explica escolhas de depreciação, reconhecimento de receitas, provisões e gerenciamento de resultados (earnings management). É a base empírica da pesquisa contábil moderna baseada em mercado e contratos.",
        practicalExample = "Uma empresa próxima de violar uma cláusula restritiva de dívida (covenant) tende a adotar critérios contábeis que aumentam o lucro corrente para evitar inadimplência técnica.",
        keyConcepts = listOf("Explicar e prever", "Plano de Bônus", "Endividamento (Covenants)", "Custos Políticos")
    ),
    TheoryContent(
        id = 2,
        title = "Teoria da Agência",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Jensen & Meckling (1976)",
        executiveSummary = "Analisa a relação contratual em que um Principal (acionista/proprietário) delega poder decisório a um Agente (gestor), gerando potenciais conflitos de interesse.",
        coreIdea = "Como tanto o principal quanto o agente buscam maximizar sua própria utilidade, o agente pode tomar decisões que não atendem ao melhor interesse do principal. Isso origina os custos de agência: custos de monitoramento, custos de vinculação contratual (bonding) e perda residual.",
        accountingApplication = "A contabilidade financeira e a auditoria independente funcionam como mecanismos essenciais de governança e monitoramento para reduzir o oportunismo gerencial e embasar contratos de incentivo.",
        practicalExample = "Acionistas exigem auditoria externa e vinculam parte do bônus da diretoria ao lucro líquido auditado ou ao retorno sobre o patrimônio para alinhar interesses.",
        keyConcepts = listOf("Principal vs. Agente", "Conflito de interesses", "Custos de monitoramento", "Perda residual")
    ),
    TheoryContent(
        id = 3,
        title = "Teoria da Sinalização",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Spence (1973); Ross (1977)",
        executiveSummary = "Explica como empresas ou gestores com informações superiores enviam sinais críveis e custosos ao mercado para se diferenciarem de concorrentes de menor qualidade.",
        coreIdea = "Quando há assimetria entre quem conhece o real valor de um ativo e quem o avalia de fora, declarações baratas não convencem. O sinal só é crível se for difícil ou caro de ser imitado por empresas de pior desempenho.",
        accountingApplication = "Justifica decisões como contratar auditorias de alta reputação (Big Four), divulgar informações voluntárias detalhadas, distribuir dividendos consistentes ou adotar padrões internacionais antes da obrigatoriedade.",
        practicalExample = "Uma companhia sólida divulga voluntariamente relatórios auditados com maior nível de detalhamento de fluxos de caixa para obter taxas de juros menores na captação de debêntures.",
        keyConcepts = listOf("Sinal crível e custoso", "Diferenciação no mercado", "Auditoria e dividendos", "Redução de incerteza")
    ),
    TheoryContent(
        id = 4,
        title = "Teoria dos Stakeholders",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        authorsAndYear = "R. Edward Freeman (1984); Mitchell et al. (1997)",
        executiveSummary = "Sustenta que a organização deve criar valor e prestar contas não apenas aos acionistas, mas a todos os grupos que afetam ou são afetados por suas atividades.",
        coreIdea = "Divide-se em vertentes descritiva, instrumental e normativa. O modelo de saliência de Mitchell, Agle e Wood classifica os stakeholders segundo três atributos: poder, legitimidade e urgência.",
        accountingApplication = "Amplia o escopo dos relatórios contábeis além do lucro líquido, incorporando a Demonstração do Valor Adicionado (DVA), relatórios de sustentabilidade e indicadores voltados a empregados, clientes, fornecedores, governo e comunidade.",
        practicalExample = "Uma mineradora elabora sua DVA e relatórios periódicos detalhando geração de empregos, tributos pagos e investimentos comunitários para dialogar com moradores locais e reguladores.",
        keyConcepts = listOf("Partes interessadas", "Saliência: poder/legitimidade/urgência", "Prestação de contas ampla", "DVA")
    ),
    TheoryContent(
        id = 5,
        title = "Teoria da Legitimidade",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        authorsAndYear = "Lindblom (1994); Suchman (1995); Deegan (2002)",
        executiveSummary = "Propõe que a sobrevivência da empresa depende de um contrato social implícito: suas operações e valores devem parecer congruentes com as normas da sociedade.",
        coreIdea = "Quando a sociedade percebe que a empresa violou expectativas éticas ou ambientais, surge uma lacuna de legitimidade (legitimacy gap). Para fechar essa lacuna, a gestão usa estratégias de comunicação para ganhar, manter ou reparar legitimidade.",
        accountingApplication = "Explica por que empresas de setores ambientalmente sensíveis aumentam drasticamente suas divulgações socioambientais após crises ou acidentes, usando a contabilidade como instrumento de legitimação simbólica ou substantiva.",
        practicalExample = "Após um vazamento de óleo, uma empresa petrolífera passa a publicar extensas notas explicativas e relatórios ESG destacando metas de recuperação ambiental.",
        keyConcepts = listOf("Contrato social implícito", "Lacuna de legitimidade", "Manutenção e reparo", "Divulgação socioambiental")
    ),
    TheoryContent(
        id = 6,
        title = "Teoria Institucional",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        authorsAndYear = "Meyer & Rowan (1977); DiMaggio & Powell (1983); Burns & Scapens (2000)",
        executiveSummary = "Argumenta que as práticas organizacionais e contábeis moldam-se por pressões institucionais, regras culturais e busca por aceitação social, e não apenas por eficiência técnica.",
        coreIdea = "As organizações tornam-se semelhantes ao longo do tempo por meio do isomorfismo: coercitivo (leis e reguladores), mimético (imitação de líderes sob incerteza) e normativo (profissionalização e conselhos de classe). Pode haver desacoplamento (decoupling) entre a prática formal e a rotina real.",
        accountingApplication = "Explica a adoção global das normas IFRS, a padronização do orçamento público e a criação de comitês de auditoria ou compliance mesmo quando o ganho operacional imediato é incerto.",
        practicalExample = "Um hospital regional adota o mesmo sistema de custeio e relatório de governança de grandes redes privadas para parecer moderno e confiável perante credores e órgãos acreditadores.",
        keyConcepts = listOf("Isomorfismo coercitivo", "Isomorfismo mimético", "Isomorfismo normativo", "Desacoplamento (Decoupling)")
    ),
    TheoryContent(
        id = 7,
        title = "Teoria da Contingência",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        authorsAndYear = "Lawrence & Lorsch (1967); Otley (1980)",
        executiveSummary = "Afirma que não existe um sistema contábil ou de controle gerencial universalmente ideal: sua eficácia depende do ajuste às condições internas e externas da organização.",
        coreIdea = "O desenho do sistema de informações contábeis varia conforme fatores contingenciais como incerteza ambiental, tecnologia produtiva, porte da empresa, estratégia competitiva (custo vs. diferenciação) e estrutura organizacional.",
        accountingApplication = "Orienta a Contabilidade Gerencial e a Controladoria na escolha entre orçamento rígido ou flexível, custeio por absorção ou ABC, e métricas financeiras versus não financeiras (Balanced Scorecard).",
        practicalExample = "Uma startup de tecnologia em ambiente altamente instável utiliza relatórios semanais ágeis e métricas de fluxo de caixa, enquanto uma indústria siderúrgica consolidada usa orçamentos anuais detalhados e custo-padrão.",
        keyConcepts = listOf("Ausência de modelo único", "Fatores contingenciais", "Ajuste (Fit) organizacional", "Contabilidade Gerencial")
    ),
    TheoryContent(
        id = 8,
        title = "Teoria da Escolha e Utilidade da Informação",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Demski & Feltham (1976); Beaver (1998)",
        executiveSummary = "Concebe a Contabilidade como um sistema econômico produtor de sinais informacionais cujo valor reside na capacidade de aprimorar decisões sob incerteza.",
        coreIdea = "Baseada na teoria da decisão estatística e utilidade esperada, avalia um relatório contábil comparando o ganho na qualidade da decisão do usuário contra o custo de produzir e processar a informação.",
        accountingApplication = "Sustenta o paradigma da utilidade da informação para o usuário (Decision-Usefulness), norteando a Estrutura Conceitual (CPC 00) quanto à relevância, representação fidedigna e restrição de custo.",
        practicalExample = "Antes de exigir uma nova nota explicativa complexa sobre instrumentos financeiros, o normatizador avalia se o benefício informacional para investidores supera o custo de preparação pelas empresas.",
        keyConcepts = listOf("Decision-Usefulness", "Decisão sob incerteza", "Relação custo x benefício", "Estrutura Conceitual")
    ),
    TheoryContent(
        id = 9,
        title = "Teoria da Informação e Assimetria Informacional",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        authorsAndYear = "Akerlof (1970); Stiglitz (2000)",
        executiveSummary = "Analisa os efeitos econômicos quando uma das partes em uma transação possui mais ou melhores informações do que a outra.",
        coreIdea = "A assimetria gera duas falhas centrais de mercado: seleção adversa (antes do contrato, quando bons e maus ativos se confundem, como no 'mercado de limões' de Akerlof) e risco moral / moral hazard (após o contrato, quando ações ocultas prejudicam quem confia).",
        accountingApplication = "Demonstrações financeiras auditadas, notas explicativas e governança existem precisamente para reduzir a assimetria entre administradores (insiders) e investidores/credores (outsiders), aumentando a liquidez do mercado.",
        practicalExample = "Sem balanços confiáveis, investidores exigiriam descontos severos sobre ações de todas as empresas por temerem comprar companhias financeiramente deterioradas.",
        keyConcepts = listOf("Seleção adversa (ex-ante)", "Risco moral (ex-post)", "Insiders vs. Outsiders", "Liquidez de mercado")
    ),
    TheoryContent(
        id = 10,
        title = "Teoria da Estruturação",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        authorsAndYear = "Anthony Giddens (1984); Macintosh & Scapens (1990)",
        executiveSummary = "Supera o conflito entre determinismo estrutural e ação individual ao propor a dualidade da estrutura: regras sociais moldam pessoas e são continuamente reproduzidas ou transformadas por elas.",
        coreIdea = "Giddens distingue três dimensões interligadas na interação social: Significação (esquemas interpretativos e linguagem), Dominação (recursos alocativos e autoritários) e Legitimação (normas e valores morais).",
        accountingApplication = "Na contabilidade gerencial, orçamentos e relatórios de desempenho funcionam como estruturas interpretativas (significação), instrumentos de controle de recursos (dominação) e critérios morais de responsabilidade (legitimação).",
        practicalExample = "Um sistema orçamentário define o que a empresa chama de 'eficiência' (significação), dá poder ao controller sobre verbas (dominação) e justifica bônus ou cortes (legitimação), podendo ser reinterpretado pelos gerentes no dia a dia.",
        keyConcepts = listOf("Dualidade da estrutura", "Significação", "Dominação", "Legitimação")
    )
)
