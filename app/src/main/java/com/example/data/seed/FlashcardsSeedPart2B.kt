package com.example.data.seed

import com.example.data.model.FlashcardItem
import com.example.data.model.TheoryCluster

internal val flashcardsPart2B = listOf(
    // 16. Teoria da Cultura Organizacional
    FlashcardItem(46, 16, "Teoria da Cultura Organizacional", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Quais são os 3 níveis da cultura organizacional descritos por Edgar Schein?",
        "Artefatos visíveis, Valores declarados e Pressupostos básicos inconscientes",
        listOf(
            "Ativo Circulante, Passivo Exigível e Patrimônio Líquido",
            "Coercitivo, Mimético e Normativo",
            "Plano de Bônus, Dívida e Custos Políticos"
        ),
        "Schein organiza a cultura da camada mais visível (artefatos/sistemas) até as crenças profundas compartilhadas (pressupostos).",
        "Trocar apenas um ERP ou manual (artefato) costuma falhar se os pressupostos básicos da equipe forem contrários.",
        "A empresa exibe cartaz de 'Transparência' (valor), mas todos temem punição ao relatar erros (pressuposto)."
    ),
    FlashcardItem(47, 16, "Teoria da Cultura Organizacional", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Quais valores contábeis Sidney Gray (1988) relacionou às dimensões culturais de Hofstede?",
        "Profissionalismo, Uniformidade, Conservadorismo e Sigilo",
        listOf(
            "Seleção Adversa, Risco Moral, Sinalização e Unraveling",
            "Especificidade, Frequência, Incerteza e Oportunismo",
            "Triple Bottom Line, Externalidades, DVA e GRI"
        ),
        "Gray mostrou como traços culturais nacionais (como aversão à incerteza) moldam conservadorismo, sigilo e uniformidade das práticas contábeis.",
        "Mesmo sob normas IFRS idênticas, estimativas e nível de evidenciação variam entre países por fatores culturais.",
        "Em culturas com alta aversão à incerteza, contadores tendem a ser mais conservadores e menos abertos em notas voluntárias."
    ),
    FlashcardItem(48, 16, "Teoria da Cultura Organizacional", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "De que modo a cultura interna influencia a eficácia dos controles e o risco de fraude?",
        "Um clima ético e exemplo da liderança ('tone at the top') fortalecem relatos íntegros",
        listOf(
            "A cultura organizacional não afeta decisões humanas sobre números",
            "Metas agressivas com punição por más notícias sempre reduzem fraudes",
            "Somente o código de barras do estoque determina a ética da firma"
        ),
        "Valores vividos na prática moldam o que funcionários consideram aceitável diante de pressões por resultado.",
        "Controles formais escritos perdem força se a cultura real recompensar atalhos antiéticos.",
        "Quando líderes punem quem aponta perdas reais, equipes passam a adiar baixas contábeis por medo."
    ),

    // 17. Teoria da Riqueza dos Acionistas
    FlashcardItem(49, 17, "Teoria da Riqueza dos Acionistas", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é o objetivo primordial da firma segundo a Teoria da Riqueza dos Acionistas?",
        "Maximizar o valor econômico de longo prazo pertencente aos acionistas",
        listOf(
            "Distribuir toda a receita bruta igualmente sem considerar retorno de capital",
            "Priorizar exclusivamente o aumento de despesas administrativas",
            "Eliminar qualquer retorno financeiro sobre o patrimônio líquido"
        ),
        "Friedman e Rappaport argumentam que, como titulares residuais, os acionistas assumem o risco último do negócio.",
        "Ser 'titular residual' significa receber apenas depois que salários, fornecedores, juros e impostos foram quitados.",
        "Cada projeto aprovado deve gerar retorno acima do custo de oportunidade exigido pelos investidores."
    ),
    FlashcardItem(50, 17, "Teoria da Riqueza dos Acionistas", TheoryCluster.ECONOMY_CONTRACTS,
        "Por que métricas como o EVA superam o lucro líquido tradicional na visão da Riqueza dos Acionistas?",
        "Porque o EVA deduz também o custo de oportunidade do capital próprio investido pelos sócios",
        listOf(
            "Porque o EVA ignora impostos, salários e custos dos produtos vendidos",
            "Porque o EVA mede apenas emissões de carbono e ações comunitárias",
            "Porque o lucro líquido já desconta dividendos como despesa operacional"
        ),
        "O lucro contábil desconta juros de terceiros, mas não o custo do capital dos acionistas; EVA e Fluxo de Caixa Descontado capturam criação real de valor.",
        "Ter lucro contábil positivo não garante criação de riqueza se o ganho for menor que o custo de oportunidade do capital.",
        "Uma firma lucra R$ 100 mil sobre R$ 2 milhões investidos que renderiam R$ 200 mil no mercado: destruiu valor (EVA negativo)."
    ),
    FlashcardItem(51, 17, "Teoria da Riqueza dos Acionistas", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é a principal crítica dirigida à Teoria da Riqueza dos Acionistas?",
        "Estimular visão de curto prazo (short-termism) negligenciando outros stakeholders",
        listOf(
            "Incentivar investimentos excessivos sem foco em retorno de capital",
            "Proibir totalmente o uso de fluxo de caixa descontado em finanças",
            "Dar prioridade absoluta a sindicatos e ONGs acima dos sócios"
        ),
        "Quando mal aplicada por metas trimestrais, pode gerar cortes destrutivos em P&D, pessoas e meio ambiente.",
        "Contraste clássico em prova: Riqueza dos Acionistas (foco no proprietário) vs. Teoria dos Stakeholders (múltiplos grupos).",
        "Cortar manutenção preventiva apenas para inflar o lucro deste trimestre prejudica a empresa nos anos seguintes."
    ),

    // 18. Teoria da Contabilidade Social e Ambiental
    FlashcardItem(52, 18, "Teoria da Contabilidade Social e Ambiental", TheoryCluster.SOCIETY_INSTITUTIONS,
        "O que expressa o conceito de 'Triple Bottom Line' (John Elkington)?",
        "Avaliar desempenho nas dimensões Econômica, Social e Ambiental (Profit, People, Planet)",
        listOf(
            "Analisar exclusivamente três linhas de receita na DRE tradicional",
            "Dividir o balanço patrimonial entre matriz e duas filiais",
            "Calcular três taxas diferentes de depreciação acelerada"
        ),
        "Gray, Owen & Adams e a corrente socioambiental defendem que a sustentabilidade exige prestar contas além do lucro financeiro.",
        "Os 3 Ps não substituem a saúde econômica; integram resultado financeiro, impacto humano e responsabilidade ecológica.",
        "Uma indústria publica metas e resultados financeiros junto com segurança no trabalho e redução de emissões de CO₂."
    ),
    FlashcardItem(53, 18, "Teoria da Contabilidade Social e Ambiental", TheoryCluster.SOCIETY_INSTITUTIONS,
        "O que são 'externalidades' e por que a Contabilidade Social e Ambiental se preocupa com elas?",
        "Impactos impostos a terceiros ou à natureza que ficam fora dos preços comuns de mercado",
        listOf(
            "Vendas realizadas para clientes residentes em outros países",
            "Despesas de viagem pagas aos diretores externos da companhia",
            "Empréstimos bancários captados em moeda estrangeira"
        ),
        "Sem contabilização ampliada, custos como poluição ou degradação comunitária ficam invisíveis no lucro tradicional.",
        "Hoje essa agenda conecta-se diretamente à DVA, relatórios GRI, Relato Integrado e normas IFRS S1 e S2.",
        "Poluir um rio sem pagar pela recuperação gera custo real para a sociedade que não aparece na DRE comum."
    ),
    FlashcardItem(54, 18, "Teoria da Contabilidade Social e Ambiental", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Como questões ambientais afetam concretamente o Balanço Patrimonial e o Resultado?",
        "Por provisões e passivos ambientais, créditos de carbono e perdas por recuperabilidade",
        listOf(
            "Não afetam os números contábeis, aparecendo apenas em campanhas publicitárias",
            "Entram exclusivamente como aumento gratuito do capital social",
            "Eliminam a obrigação de reconhecer obrigações futuras de restauração"
        ),
        "Obrigações legais ou construtivas de despoluição e reflorestamento geram passivos e despesas mensuráveis no patrimônio.",
        "Contabilidade Ambiental não é mero texto institucional: possui reconhecimento, mensuração e impacto patrimonial direto.",
        "Ao iniciar mineração, a companhia registra provisão no passivo pelo custo estimado de recuperação ambiental futura."
    ),

    // 19. Teoria Evolucionária
    FlashcardItem(55, 19, "Teoria Evolucionária", TheoryCluster.CRITICAL_EVOLUTIONARY,
        "Na Teoria Evolucionária (Nelson & Winter, 1982), qual é o equivalente organizacional dos 'genes'?",
        "As rotinas organizacionais, que passam por variação, seleção e retenção",
        listOf(
            "Os contratos de empréstimo bancário de curto prazo",
            "Os dividendos distribuídos ao final do exercício fiscal",
            "As opiniões isoladas de investidores no mercado de ações"
        ),
        "Rotinas acumulam conhecimento tácito sobre como trabalhar e evoluem incrementalmente conforme pressões competitivas.",
        "Ao contrário da teoria neoclássica de otimização instantânea, a mudança evolucionária é gradual e experimental.",
        "Um escritório testa novo fluxo digital de conciliação (variação), aprova o ganho de eficiência (seleção) e padroniza (retenção)."
    ),
    FlashcardItem(56, 19, "Teoria Evolucionária", TheoryCluster.CRITICAL_EVOLUTIONARY,
        "O que significa 'path dependence' (dependência da trajetória) na evolução contábil?",
        "As práticas atuais são fortemente condicionadas pelas rotinas e escolhas do passado",
        listOf(
            "As empresas esquecem toda sua história no dia 1º de janeiro de cada ano",
            "Todas as firmas chegam sempre ao mesmo sistema independente da origem",
            "A contabilidade só depende de previsões matemáticas futuras"
        ),
        "A trajetória histórica limita e orienta quais caminhos de mudança são viáveis e compreensíveis para a organização.",
        "Não basta olhar a norma vigente hoje para entender um sistema contábil; o legado institucional importa muito.",
        "Mesmo após convergência IFRS, processos internos brasileiros ainda refletem hábitos da forte tradição fiscal histórica."
    ),
    FlashcardItem(57, 19, "Teoria Evolucionária", TheoryCluster.CRITICAL_EVOLUTIONARY,
        "Por que sistemas de Contabilidade Gerencial costumam resistir a mudanças bruscas na visão evolucionária?",
        "Porque rotinas consolidadas dão estabilidade e guardam o aprendizado tácito da equipe",
        listOf(
            "Porque contadores têm proibição legal de usar novas tecnologias",
            "Porque nenhuma empresa precisa coordenar departamentos internos",
            "Porque toda inovação reduz imediatamente a produtividade a zero para sempre"
        ),
        "Substituir rotinas de uma só vez rompe a memória operacional; adaptações bem-sucedidas ocorrem passo a passo.",
        "Autores essenciais para lembrar: Richard Nelson e Sidney Winter (1982).",
        "Ao implantar novo ERP, setores mantêm controles paralelos conhecidos enquanto assimilam gradualmente as novas rotinas."
    )
)
