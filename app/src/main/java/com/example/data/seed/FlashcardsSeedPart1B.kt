package com.example.data.seed

import com.example.data.model.FlashcardItem
import com.example.data.model.TheoryCluster

internal val flashcardsPart1B = listOf(
    // 6. Teoria Institucional
    FlashcardItem(16, 6, "Teoria Institucional", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Por que organizações diferentes acabam ficando tão parecidas em suas práticas contábeis?",
        "Por pressões institucionais de aceitação e conformidade, não só por eficiência técnica",
        listOf(
            "Porque todas têm exatamente o mesmo porte e a mesma tecnologia",
            "Porque gestores nunca sofrem influência de leis ou associações",
            "Porque a contabilidade proíbe qualquer adaptação setorial"
        ),
        "DiMaggio & Powell explicam que a busca por legitimidade institucional gera homogeneização (isomorfismo) entre organizações.",
        "A Teoria Institucional contrasta com explicações puramente econômicas: às vezes uma prática é adotada para parecer moderna e confiável.",
        "Hospitais regionais adotam modelos de governança iguais aos de grandes redes para conquistar credibilidade perante acreditadores."
    ),
    FlashcardItem(17, 6, "Teoria Institucional", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Qual a diferença entre isomorfismo Coercitivo, Mimético e Normativo?",
        "Coercitivo vem de leis/reguladores; Mimético da imitação sob incerteza; Normativo da profissão",
        listOf(
            "Coercitivo vem de clientes; Mimético vem do fisco; Normativo vem de bônus",
            "Coercitivo é voluntário; Mimético é obrigatório por lei; Normativo é ilegal",
            "Todos os três significam exatamente copiar o concorrente mais lucrativo"
        ),
        "Cada pressão tem origem distinta: imposição legal (coercitivo), resposta à incerteza copiando líderes (mimético) e formação profissional (normativo).",
        "Não confunda mimético (imitar pares por incerteza) com normativo (padrões difundidos por universidades, conselhos e auditores).",
        "Cumprir norma da CVM é coercitivo; copiar relatório ESG da líder é mimético; seguir padrões aprendidos no CRC é normativo."
    ),
    FlashcardItem(18, 6, "Teoria Institucional", TheoryCluster.SOCIETY_INSTITUTIONS,
        "O que significa 'desacoplamento' (decoupling) na Teoria Institucional?",
        "Adotar uma prática formal 'no papel' para parecer conforme, mantendo a rotina real separada",
        listOf(
            "Separar a contabilidade financeira da contabilidade tributária por decreto",
            "Demitir auditores externos após a aprovação do balanço anual",
            "Dividir uma empresa em duas filiais para pagar menos impostos"
        ),
        "Meyer & Rowan mostram que empresas criam estruturas cerimoniais para ganhar legitimidade externa sem perturbar sua operação diária.",
        "Desacoplamento não é fraude fiscal nem cisão societária; é o abismo entre o manual oficial e o trabalho cotidiano.",
        "A empresa aprova um manual de orçamento participativo para exibir à auditoria, mas o diretor continua decidindo tudo sozinho."
    ),

    // 7. Teoria da Contingência
    FlashcardItem(19, 7, "Teoria da Contingência", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Existe um sistema de contabilidade gerencial único e ideal para qualquer empresa?",
        "Não; a eficácia do sistema depende do ajuste (fit) ao contexto específico de cada organização",
        listOf(
            "Sim; todas devem adotar exatamente o mesmo orçamento anual rígido",
            "Sim; basta copiar o plano de contas das maiores multinacionais",
            "Não; porque nenhuma empresa precisa de controle gerencial formal"
        ),
        "Otley (1980) consolida que não há desenho contábil universalmente ótimo: tudo depende das contingências internas e externas.",
        "Se uma alternativa afirmar que existe 'um único modelo melhor para todos', ela contradiz a essência da Teoria da Contingência.",
        "Uma startup em mercado instável usa projeções semanais ágeis, enquanto uma siderúrgica madura usa orçamento anual detalhado."
    ),
    FlashcardItem(20, 7, "Teoria da Contingência", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Quais fatores contingenciais moldam mais fortemente a Contabilidade Gerencial?",
        "Incerteza ambiental, tecnologia, porte da empresa, estratégia e estrutura organizacional",
        listOf(
            "Apenas o saldo de provisões judiciais e passivos contingentes",
            "Somente a taxa básica de juros e a cotação diária do dólar",
            "Exclusivamente a idade dos sócios fundadores da companhia"
        ),
        "Essas variáveis determinam que tipo de orçamento, sistema de custeio e indicadores apoiam melhor a gestão.",
        "Pegadinha clássica: 'contingência' aqui é condição contextual da gestão, NÃO 'passivo contingente' trabalhista ou fiscal.",
        "Com o crescimento do porte e descentralização, a empresa implanta centros de responsabilidade e relatórios por unidade."
    ),
    FlashcardItem(21, 7, "Teoria da Contingência", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Quando o ambiente externo fica muito incerto, como a contabilidade gerencial deve mudar?",
        "Tornar-se mais frequente, prospectiva (focada no futuro) e rica em dados não financeiros",
        listOf(
            "Publicar relatórios apenas uma vez a cada dois anos",
            "Focar exclusivamente em custos históricos de exercícios antigos",
            "Eliminar qualquer acompanhamento de fluxo de caixa e metas"
        ),
        "Em ambientes turbulentos, dados passados anuais ficam obsoletos rápido; gestores precisam de sinais rápidos e projeções.",
        "Quanto maior a incerteza ambiental, menor a utilidade de orçamentos rígidos e imutáveis.",
        "Uma rede de varejo passa a rodar revisões mensais (rolling forecast) com métricas de giro e satisfação de clientes."
    ),

    // 8. Teoria da Escolha e Utilidade da Informação
    FlashcardItem(22, 8, "Teoria da Escolha e Utilidade da Informação", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é o critério central para avaliar a informação contábil nessa teoria?",
        "Sua capacidade de melhorar decisões econômicas dos usuários sob incerteza",
        listOf(
            "O volume máximo de páginas e tabelas incluídas no relatório",
            "A obediência cega ao custo histórico mesmo sem relevância decisória",
            "O sigilo absoluto das demonstrações perante credores e investidores"
        ),
        "Na visão Decision-Usefulness (Demski & Feltham; Beaver), a contabilidade vale na medida em que altera crenças e aprimora escolhas.",
        "Mais dados não significam automaticamente melhor informação se não ajudarem o usuário a decidir melhor.",
        "Ao ler a exposição cambial nas notas explicativas, um investidor ajusta sua estimativa de risco antes de comprar ações."
    ),
    FlashcardItem(23, 8, "Teoria da Escolha e Utilidade da Informação", TheoryCluster.ECONOMY_CONTRACTS,
        "Como a restrição de custo aparece na Teoria da Escolha e Utilidade da Informação?",
        "Uma nova informação só compensa se o ganho na decisão superar o custo de produzi-la",
        listOf(
            "A informação contábil deve ser produzida a qualquer custo, sem limites",
            "Os usuários nunca têm custo cognitivo ou financeiro para ler relatórios",
            "Apenas informações gratuitas podem constar nas demonstrações"
        ),
        "A informação é tratada como um bem econômico sujeito à relação custo-benefício (base da Estrutura Conceitual CPC 00).",
        "Ignorar o custo de preparação e auditoria é um erro comum ao analisar exigências de novos relatórios.",
        "O regulador avalia se o ganho informacional de exigir uma nova nota complexa compensa o gasto de preparação das companhias."
    ),
    FlashcardItem(24, 8, "Teoria da Escolha e Utilidade da Informação", TheoryCluster.ECONOMY_CONTRACTS,
        "Quais duas características qualitativas fundamentais decorrem do paradigma da utilidade?",
        "Relevância e Representação Fidedigna",
        listOf(
            "Sigilo e Conservadorismo extremo",
            "Uniformidade fiscal e Lucro máximo",
            "Especificidade de ativos e Custos políticos"
        ),
        "Para ser útil à decisão, a informação precisa fazer diferença na escolha (relevância) e retratar fielmente o fenômeno (fidedignidade).",
        "Sigilo e conservadorismo extremo são valores culturais estudados por Gray, não as características fundamentais do CPC 00.",
        "Uma provisão bem estimada e divulgada no prazo é relevante e fidedigna para orientar credores."
    ),

    // 9. Teoria da Informação e Assimetria Informacional
    FlashcardItem(25, 9, "Teoria da Informação e Assimetria Informacional", TheoryCluster.ECONOMY_CONTRACTS,
        "O que caracteriza a Assimetria Informacional entre gestores e investidores?",
        "Administradores (insiders) conhecem melhor a real situação da empresa que investidores externos",
        listOf(
            "Todos os participantes do mercado possuem exatamente os mesmos dados",
            "Investidores externos sabem mais sobre a rotina interna do que o CEO",
            "A contabilidade impede que os gestores vejam os balancetes internos"
        ),
        "A separação entre propriedade e gestão cria um desnível informacional natural entre insiders e outsiders.",
        "Mesmo em mercados eficientes, insiders continuam tendo acesso prévio e mais detalhado às operações.",
        "A diretoria já percebe queda nas encomendas antes de o balanço trimestral ser publicado ao mercado."
    ),
    FlashcardItem(26, 9, "Teoria da Informação e Assimetria Informacional", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é a diferença exata entre Seleção Adversa e Risco Moral (Moral Hazard)?",
        "Seleção Adversa ocorre antes do contrato (qualidade oculta); Risco Moral depois (ação oculta)",
        listOf(
            "Seleção Adversa ocorre depois do contrato; Risco Moral ocorre antes",
            "Ambos ocorrem somente após o encerramento e liquidação da empresa",
            "Seleção Adversa é erro matemático; Risco Moral é multa trabalhista"
        ),
        "Ex-ante (antes de fechar negócio) há risco de escolher uma empresa ruim disfarçada; ex-post (depois) há risco de o gestor agir de forma oportunista.",
        "Pegadinha clássica: grave 'Seleção = antes de selecionar/contratar; Moral Hazard = comportamento após o contrato'.",
        "Vender debêntures escondendo dívidas ocultas é Seleção Adversa; desviar o dinheiro emprestado para aposta arriscada é Risco Moral."
    ),
    FlashcardItem(27, 9, "Teoria da Informação e Assimetria Informacional", TheoryCluster.ECONOMY_CONTRACTS,
        "O que o 'mercado de limões' de Akerlof (1970) demonstra para a Contabilidade?",
        "Sem relatórios confiáveis, investidores descontam todas as empresas e expulsam as boas",
        listOf(
            "Empresas ruins sempre pagam juros menores que empresas sólidas",
            "A auditoria independente reduz a liquidez do mercado de capitais",
            "Compradores ignoram completamente o risco de qualidade oculta"
        ),
        "Quando não dá para separar ativos bons de ruins ('limões'), o preço médio cai, punindo quem tem alta qualidade e incentivando transparência.",
        "Transparência contábil auditada não beneficia só o investidor: protege as boas empresas contra juros abusivos.",
        "Sem balanços confiáveis, bancos exigiriam taxas altíssimas até de empresas sólidas por temerem risco oculto."
    ),

    // 10. Teoria da Estruturação
    FlashcardItem(28, 10, "Teoria da Estruturação", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "O que significa a 'dualidade da estrutura' proposta por Anthony Giddens?",
        "Regras organizacionais moldam ações humanas, mas também são recriadas por essas ações",
        listOf(
            "A estrutura jurídica nunca pode ser alterada pelos funcionários",
            "Cada gestor ignora totalmente as normas e cria regras do zero",
            "Toda empresa precisa ter exatamente duas diretorias contábeis"
        ),
        "Estrutura e agência formam uma via de mão dupla: as práticas sociais reproduzem ou transformam o sistema ao longo do tempo.",
        "Evite interpretações extremas: nem determinismo total das regras, nem voluntarismo humano sem restrições.",
        "O orçamento guia os gerentes, mas as negociações e adaptações cotidianas dos gerentes também redefinem o orçamento."
    ),
    FlashcardItem(29, 10, "Teoria da Estruturação", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Quais são as 3 modalidades analisadas na Contabilidade Gerencial por Macintosh & Scapens?",
        "Significação, Dominação e Legitimação",
        listOf(
            "Variação, Seleção e Retenção",
            "Monitoramento, Bonding e Perda Residual",
            "Relevância, Materialidade e Comparabilidade"
        ),
        "A contabilidade fornece linguagem interpretativa (significação), poder sobre recursos (dominação) e critérios morais (legitimação).",
        "Não confunda com evolução organizacional (Variação/Seleção/Retenção) nem com custos de agência.",
        "O relatório orçamentário define 'eficiência' (significação), dá poder ao controller (dominação) e justifica bônus/cortes (legitimação)."
    ),
    FlashcardItem(30, 10, "Teoria da Estruturação", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Como um sistema de custos ou orçamento exemplifica a dimensão de 'Significação'?",
        "Ao criar vocabulário e categorias compartilhadas com as quais os gestores leem a empresa",
        listOf(
            "Ao impedir qualquer comunicação entre os chefes de departamento",
            "Ao substituir os registros fiscais por opiniões informais sem números",
            "Ao garantir que nenhum custo indireto seja rateado"
        ),
        "Na estruturação, a contabilidade atua como esquema interpretativo que dá sentido compartilhado ao desempenho.",
        "Significação não é 'importância estatística'; refere-se à produção de sentido e linguagem organizacional.",
        "Termos como 'centro de custo' e 'desvio favorável' moldam como a equipe entende o que deu certo ou errado."
    )
)
