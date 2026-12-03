package com.example.data.seed

import com.example.data.model.QuizQuestionItem
import com.example.data.model.TheoryCluster

internal val quizQuestionsSeed = listOf(
    QuizQuestionItem(
        id = 1,
        theoryId = 1,
        theoryTitle = "Teoria Positiva da Contabilidade",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Uma grande empresa petrolífera, temendo criação de novos tributos sobre lucros extraordinários, escolhe métodos contábeis que reduzem o lucro reportado. Qual hipótese da Teoria Positiva explica essa decisão?",
        options = listOf(
            "Hipótese dos Custos Políticos",
            "Hipótese do Plano de Bônus",
            "Hipótese da Sinalização Positiva",
            "Hipótese da Eficiência Normativa"
        ),
        correctIndex = 0,
        explanation = "Na Teoria Positiva da Contabilidade (Watts & Zimmerman), a Hipótese dos Custos Políticos prevê que empresas grandes e visíveis escolhem práticas que reduzem o lucro reportado para evitar maior escrutínio político, regulatório ou tributário."
    ),
    QuizQuestionItem(
        id = 2,
        theoryId = 2,
        theoryTitle = "Teoria da Agência",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Na relação entre acionistas (Principal) e executivos (Agente), os gastos com auditoria independente e comitês de fiscalização são classificados na Teoria da Agência como:",
        options = listOf(
            "Custos de transação ex-ante",
            "Custos de monitoramento",
            "Custos proprietários de divulgação",
            "Perda residual inevitável"
        ),
        correctIndex = 1,
        explanation = "Segundo Jensen & Meckling (1976), os custos incorridos pelo Principal para acompanhar e controlar o comportamento do Agente — como auditoria e controles internos — são custos de monitoramento."
    ),
    QuizQuestionItem(
        id = 3,
        theoryId = 3,
        theoryTitle = "Teoria da Sinalização",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Para que uma decisão financeira ou contábil funcione como um sinal eficaz ao mercado de capitais segundo a Teoria da Sinalização, ela deve ser:",
        options = listOf(
            "Gratuita e idêntica para todas as empresas do setor",
            "Obrigatória por lei tributária federal",
            "Custosa e difícil de ser imitada por empresas de menor qualidade",
            "Mantida em sigilo absoluto pelos auditores internos"
        ),
        correctIndex = 2,
        explanation = "Um sinal só é crível no equilíbrio separador (Spence) quando o custo de emiti-lo é proibitivo para empresas de baixa qualidade, permitindo distinguir companhias sólidas."
    ),
    QuizQuestionItem(
        id = 4,
        theoryId = 4,
        theoryTitle = "Teoria dos Stakeholders",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        question = "No modelo de saliência de Mitchell, Agle e Wood (1997) ligado à Teoria dos Stakeholders, quais três atributos determinam a prioridade dada pela gestão a um grupo interessado?",
        options = listOf(
            "Liquidez, rentabilidade e endividamento",
            "Poder, legitimidade e urgência",
            "Coerção, mimetismo e normatividade",
            "Relevância, materialidade e comparabilidade"
        ),
        correctIndex = 1,
        explanation = "Stakeholders que reúnem Poder, Legitimidade e Urgência (stakeholders definitivos) recebem prioridade imediata na gestão e na prestação de contas organizacional."
    ),
    QuizQuestionItem(
        id = 5,
        theoryId = 5,
        theoryTitle = "Teoria da Legitimidade",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        question = "Após uma grave autuação ambiental, uma companhia passa a publicar extensas seções sobre preservação em seu relatório anual. À luz da Teoria da Legitimidade, essa ação busca:",
        options = listOf(
            "Reduzir uma lacuna de legitimidade (legitimacy gap) diante do contrato social",
            "Aumentar o custo de capital próprio para afastar investidores",
            "Substituir integralmente a auditoria das demonstrações contábeis",
            "Eliminar a especificidade de ativos nos contratos industriais"
        ),
        correctIndex = 0,
        explanation = "Quando há ruptura percebida entre a conduta empresarial e as expectativas da sociedade, surge uma legitimacy gap; o disclosure é usado como estratégia de reparação de legitimidade."
    ),
    QuizQuestionItem(
        id = 6,
        theoryId = 6,
        theoryTitle = "Teoria Institucional",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        question = "Quando uma empresa adota práticas contábeis modernas apenas no discurso ou em manuais formais para cumprir aparência externa, sem aplicá-las nas rotinas reais, ocorre o fenômeno de:",
        options = listOf(
            "Risco moral (moral hazard)",
            "Desacoplamento (decoupling)",
            "Seleção adversa",
            "Path dependence"
        ),
        correctIndex = 1,
        explanation = "Meyer & Rowan (1977) definem decoupling (desacoplamento) como a separação entre a estrutura formal adotada para obter legitimidade institucional e as práticas operacionais cotidianas."
    ),
    QuizQuestionItem(
        id = 7,
        theoryId = 7,
        theoryTitle = "Teoria da Contingência",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        question = "Qual afirmação sintetiza corretamente a Teoria da Contingência aplicada à Contabilidade Gerencial (Otley, 1980)?",
        options = listOf(
            "Todas as empresas devem adotar exatamente o mesmo orçamento matricial rígido",
            "Fatores externos não exercem influência sobre os sistemas de controle",
            "A eficácia do sistema contábil depende do alinhamento a fatores como ambiente, tecnologia, porte e estratégia",
            "A contabilidade gerencial deve focar exclusivamente em custos históricos passados"
        ),
        correctIndex = 2,
        explanation = "Para a Teoria da Contingência, não há modelo contábil universalmente superior; o desempenho melhora quando há ajuste (fit) entre o sistema de controle e as variáveis contingenciais."
    ),
    QuizQuestionItem(
        id = 8,
        theoryId = 8,
        theoryTitle = "Teoria da Escolha e Utilidade da Informação",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Na Teoria da Escolha e Utilidade da Informação (Demski & Feltham), quando uma informação contábil adicional é economicamente justificável?",
        options = listOf(
            "Sempre que for gerada, independentemente do custo",
            "Apenas quando o ganho esperado na qualidade das decisões supera o custo de produzi-la",
            "Somente quando atender interesses fiscais da administração pública",
            "Exclusivamente se não alterar as expectativas dos investidores"
        ),
        correctIndex = 1,
        explanation = "A informação contábil é tratada como bem econômico: seu valor advém da melhoria na decisão esperada sob incerteza, devendo superar os custos de coleta, processamento e divulgação."
    ),
    QuizQuestionItem(
        id = 9,
        theoryId = 9,
        theoryTitle = "Teoria da Informação e Assimetria Informacional",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Um investidor não consegue distinguir empresas financeiramente saudáveis de empresas em risco antes de comprar debêntures e exige juros altos de todas. Esse problema exemplifica:",
        options = listOf(
            "Isomorfismo mimético",
            "Seleção adversa",
            "Racionalidade ilimitada",
            "Dualidade da estrutura"
        ),
        correctIndex = 1,
        explanation = "A seleção adversa ocorre ex-ante (antes da transação) devido à incapacidade do comprador de observar a real qualidade oculta da contraparte, como no 'mercado de limões' de Akerlof."
    ),
    QuizQuestionItem(
        id = 10,
        theoryId = 10,
        theoryTitle = "Teoria da Estruturação",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        question = "Na aplicação da Teoria da Estruturação (Giddens) à Contabilidade por Macintosh & Scapens, quais são as três modalidades da estrutura social?",
        options = listOf(
            "Significação, Dominação e Legitimação",
            "Variação, Seleção e Retenção",
            "Bônus, Dívida e Custos Políticos",
            "Artefatos, Valores e Pressupostos"
        ),
        correctIndex = 0,
        explanation = "A Contabilidade atua na Significação (linguagem e sentido), Dominação (controle e alocação de recursos) e Legitimação (normas morais sobre o que é correto)."
    ),
    QuizQuestionItem(
        id = 11,
        theoryId = 11,
        theoryTitle = "Teoria da Divulgação (Disclosure Theory)",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Por que uma companhia lucrativa pode optar por NÃO divulgar voluntariamente o lucro detalhado de uma nova linha de produtos?",
        options = listOf(
            "Para evitar custos proprietários, impedindo que concorrentes explorem informações estratégicas",
            "Porque a divulgação voluntária é proibida pelas normas internacionais IFRS",
            "Porque o aumento de transparência sempre eleva o custo de capital",
            "Por ausência completa de usuários interessados no mercado"
        ),
        correctIndex = 0,
        explanation = "Na Teoria da Divulgação (Verrecchia), custos proprietários ocorrem quando informações úteis a investidores também beneficiam concorrentes, levando à retenção estratégica."
    ),
    QuizQuestionItem(
        id = 12,
        theoryId = 12,
        theoryTitle = "Teoria Crítica e abordagens político-econômicas da Contabilidade",
        cluster = TheoryCluster.CRITICAL_EVOLUTIONARY,
        question = "Qual é o ponto central das abordagens críticas e político-econômicas na pesquisa contábil?",
        options = listOf(
            "A Contabilidade é puramente matemática e totalmente imune a ideologias",
            "A Contabilidade é socialmente construída, não neutra, e participa da reprodução de relações de poder e distribuição de riqueza",
            "O único papel da Contabilidade é maximizar dividendos trimestrais",
            "As normas contábeis devem ignorar conflitos trabalhistas e estatais"
        ),
        correctIndex = 1,
        explanation = "Autores como Tinker e Cooper & Sherer demonstram que a Contabilidade molda e legitima interesses de grupos dominantes, sendo inseparável do contexto político e econômico."
    ),
    QuizQuestionItem(
        id = 13,
        theoryId = 13,
        theoryTitle = "Teoria dos Custos de Transação",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Na análise de Williamson, quando um insumo exige equipamentos altamente dedicados que não têm uso alternativo fácil (alta especificidade de ativos), a tendência é:",
        options = listOf(
            "Comprar no mercado spot sem contrato formal",
            "Internalizar a produção (integração vertical) ou adotar governança contratual rígida",
            "Eliminar qualquer controle de custos internos",
            "Terceirizar totalmente sem monitoramento"
        ),
        correctIndex = 1,
        explanation = "Alta especificidade de ativos eleva o risco de comportamento oportunista pós-contratual (hold-up), tornando a hierarquia interna mais eficiente que o mercado aberto."
    ),
    QuizQuestionItem(
        id = 14,
        theoryId = 14,
        theoryTitle = "Teoria da Dependência de Recursos",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        question = "Segundo Pfeffer & Salancik (1978), o que explica a influência de grandes bancos ou investidores institucionais sobre o formato dos relatórios de uma empresa?",
        options = listOf(
            "O controle exercido por esses atores sobre recursos financeiros críticos para a sobrevivência organizacional",
            "A mera imitação casual sem vínculo econômico",
            "A ausência de racionalidade limitada nos gestores",
            "O princípio da entidade jurídica isolada do ambiente"
        ),
        correctIndex = 0,
        explanation = "A dependência de recursos críticos externos confere poder aos detentores desses recursos, levando a organização a adaptar governança e divulgação para garantir acesso contínuo."
    ),
    QuizQuestionItem(
        id = 15,
        theoryId = 15,
        theoryTitle = "Teoria Comportamental",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        question = "O conceito de 'racionalidade limitada' (bounded rationality), fundamental na Teoria Comportamental de Herbert Simon, estabelece que os decisores:",
        options = listOf(
            "Processam infinitas informações instantaneamente sem custo cognitivo",
            "Nunca sofrem influência de heurísticas ou vieses psicológicos",
            "Tomam decisões sob limites cognitivos e de tempo, buscando soluções satisfatórias (satisficing)",
            "Ignoram completamente metas e incentivos organizacionais"
        ),
        correctIndex = 2,
        explanation = "Devido a restrições cognitivas, informacionais e temporais, seres humanos não maximizam de forma perfeita; buscam alternativas satisfatórias e usam atalhos mentais (heurísticas)."
    ),
    QuizQuestionItem(
        id = 16,
        theoryId = 16,
        theoryTitle = "Teoria da Cultura Organizacional",
        cluster = TheoryCluster.ORGANIZATION_BEHAVIOR,
        question = "Na matriz clássica de Sidney Gray (1988), derivada dos estudos culturais de Hofstede, quais pares representam valores contábeis influenciados pela cultura?",
        options = listOf(
            "Conservadorismo vs. Otimismo e Sigilo vs. Transparência",
            "Seleção Adversa vs. Risco Moral",
            "Ativo Circulante vs. Passivo Não Circulante",
            "Custeio ABC vs. Custeio Variável"
        ),
        correctIndex = 0,
        explanation = "Gray propôs quatro dimensões de valores contábeis (Profissionalismo, Uniformidade, Conservadorismo e Sigilo) moldadas pela cultura social e organizacional."
    ),
    QuizQuestionItem(
        id = 17,
        theoryId = 17,
        theoryTitle = "Teoria da Riqueza dos Acionistas",
        cluster = TheoryCluster.ECONOMY_CONTRACTS,
        question = "Por que métricas como o EVA (Valor Econômico Agregado) são preferidas pela abordagem da Riqueza dos Acionistas em relação ao lucro líquido isolado?",
        options = listOf(
            "Porque o EVA desconsidera impostos e despesas financeiras",
            "Porque o EVA deduz o custo de oportunidade do capital total investido, medindo criação real de valor",
            "Porque o EVA elimina a necessidade de fluxo de caixa",
            "Porque o EVA mede exclusivamente impactos ambientais"
        ),
        correctIndex = 1,
        explanation = "Criar riqueza para o acionista exige gerar retorno acima do custo de oportunidade do capital investido (WACC), algo capturado pelo EVA e pelo Fluxo de Caixa Descontado."
    ),
    QuizQuestionItem(
        id = 18,
        theoryId = 18,
        theoryTitle = "Teoria da Contabilidade Social e Ambiental",
        cluster = TheoryCluster.SOCIETY_INSTITUTIONS,
        question = "Qual é o papel central da Contabilidade Social e Ambiental diante das externalidades geradas pelas empresas?",
        options = listOf(
            "Ocultar passivos ambientais para preservar o lucro de curto prazo",
            "Mensurar e evidenciar impactos sociais e ambientais não capturados plenamente pelo mercado tradicional (Triple Bottom Line)",
            "Restringir os relatórios contábeis apenas ao pagamento de dividendos",
            "Substituir o Balanço Patrimonial por opiniões informais"
        ),
        correctIndex = 1,
        explanation = "A Contabilidade Social e Ambiental amplia o escopo da accountability para incluir dimensões sociais e ecológicas, tornando visíveis externalidades e compromissos ESG."
    ),
    QuizQuestionItem(
        id = 19,
        theoryId = 19,
        theoryTitle = "Teoria Evolucionária",
        cluster = TheoryCluster.CRITICAL_EVOLUTIONARY,
        question = "Na Teoria Evolucionária (Nelson & Winter, 1982), qual elemento cumpre papel análogo ao dos 'genes' na transmissão de capacidades organizacionais e contábeis?",
        options = listOf(
            "As rotinas organizacionais",
            "Os dividendos extraordinários",
            "Os contratos de curto prazo no mercado spot",
            "As cláusulas restritivas de debêntures"
        ),
        correctIndex = 0,
        explanation = "Rotinas organizacionais armazenam conhecimento tácito e práticas recorrentes da empresa, sofrendo variação, seleção competitiva e retenção ao longo da trajetória histórica."
    )
)
