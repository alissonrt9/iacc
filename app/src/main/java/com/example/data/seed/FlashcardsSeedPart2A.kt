package com.example.data.seed

import com.example.data.model.FlashcardItem
import com.example.data.model.TheoryCluster

internal val flashcardsPart2A = listOf(
    // 11. Teoria da Divulgação (Disclosure Theory)
    FlashcardItem(31, 11, "Teoria da Divulgação (Disclosure Theory)", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é o dilema econômico central estudado pela Teoria da Divulgação?",
        "Equilibrar ganhos de liquidez/menor custo de capital contra custos proprietários e de preparo",
        listOf(
            "Decidir se a empresa deve pagar ou sonegar impostos federais",
            "Escolher entre contratar contadores internos ou demitir o conselho",
            "Substituir todas as demonstrações financeiras por anúncios em redes sociais"
        ),
        "Verrecchia e Dye analisam até que ponto vale divulgar voluntariamente quando há benefícios de mercado e custos estratégicos.",
        "Divulgar tudo voluntariamente nem sempre é ótimo se revelar segredos valiosos aos rivais.",
        "Uma varejista divulga metas gerais de crescimento para atrair investidores, mas omite margens exatas de um novo produto."
    ),
    FlashcardItem(32, 11, "Teoria da Divulgação (Disclosure Theory)", TheoryCluster.ECONOMY_CONTRACTS,
        "O que são 'custos proprietários' na Teoria da Divulgação?",
        "Prejuízos competitivos ao revelar dados estratégicos que concorrentes podem explorar",
        listOf(
            "Os honorários pagos aos proprietários da empresa no fim do mês",
            "O custo de comprar impressoras e software para gerar o balanço",
            "As taxas cobradas pela Junta Comercial para arquivar atas"
        ),
        "Quando informações úteis para investidores também ajudam concorrentes a copiar preços, clientes ou P&D, surge custo proprietário.",
        "Pegadinha pelo nome: 'proprietário' aqui significa informação exclusiva/estratégica do negócio, não salário do dono.",
        "Abrir a rentabilidade detalhada de um nicho altamente lucrativo atrai concorrentes diretos rapidamente."
    ),
    FlashcardItem(33, 11, "Teoria da Divulgação (Disclosure Theory)", TheoryCluster.ECONOMY_CONTRACTS,
        "O que explica o 'efeito unraveling' quando uma empresa fica em silêncio sobre dados voluntários?",
        "Investidores assumem que quem cala retém más notícias e aplicam desconto no preço da ação",
        listOf(
            "O mercado premia o silêncio absoluto elevando automaticamente o valor da firma",
            "Concorrentes ficam impedidos de operar no mesmo setor econômico",
            "A auditoria independente cancela automaticamente a obrigatoriedade do balanço"
        ),
        "Em equilíbrio sem custos de divulgação, o receio de parecer esconder má notícia empurra boas empresas a divulgarem.",
        "Na prática o unraveling não é completo justamente por existirem custos proprietários e dúvida se o gestor já tem a informação.",
        "Se todas as empresas do setor publicam projeções e só uma silencia, suas ações tendem a sofrer desconfiança."
    ),

    // 12. Teoria Crítica e abordagens político-econômicas
    FlashcardItem(34, 12, "Teoria Crítica e abordagens político-econômicas da Contabilidade", TheoryCluster.CRITICAL_EVOLUTIONARY,
        "Por que a Teoria Crítica rejeita a ideia de que a Contabilidade é uma técnica neutra?",
        "Porque suas regras refletem relações de poder e privilegiam certos interesses econômicos",
        listOf(
            "Porque contadores usam calculadoras diferentes em cada país",
            "Porque o balanço patrimonial não possui colunas de ativo e passivo",
            "Porque a legislação tributária muda apenas uma vez por século"
        ),
        "Autores críticos (Tinker; Cooper & Sherer) mostram que escolher o que vira 'custo' ou 'lucro' carrega visão política e distributiva.",
        "Não confunda neutralidade científica idealizada no CPC 00 com neutralidade social: a corrente crítica questiona a quem os números servem.",
        "Tratar salários apenas como 'custo a comprimir' naturaliza demissões para elevar o retorno do capital."
    ),
    FlashcardItem(35, 12, "Teoria Crítica e abordagens político-econômicas da Contabilidade", TheoryCluster.CRITICAL_EVOLUTIONARY,
        "O que diferencia as abordagens político-econômicas da pesquisa positivista tradicional?",
        "Questionam estruturas de poder, ideologia, Estado e distribuição desigual da riqueza",
        listOf(
            "Aceitam todas as regras de mercado como perfeitas e imutáveis",
            "Focam exclusivamente em testar correlações de preço de ações na bolsa",
            "Ignoram completamente o papel de sindicatos, governo e sociedade"
        ),
        "Inspiradas na economia política e Escola de Frankfurt, investigam crises, privatizações e conflitos entre capital e trabalho.",
        "'Crítica' aqui significa análise estrutural emancipatória, e não simples reclamação sem fundamento teórico.",
        "Analisar como métricas contábeis foram usadas para justificar cortes salariais ou privatizações estratégicas."
    ),
    FlashcardItem(36, 12, "Teoria Crítica e abordagens político-econômicas da Contabilidade", TheoryCluster.CRITICAL_EVOLUTIONARY,
        "Qual é a principal objeção crítica ao conceito tradicional de lucro como medida de 'eficiência'?",
        "Ele exclui custos sociais e ambientais transferidos para trabalhadores e comunidade",
        listOf(
            "Ele inclui investimentos demais em segurança do trabalho e meio ambiente",
            "Ele sempre superestima os salários pagos aos operários da fábrica",
            "Ele proíbe qualquer comparação entre receitas e despesas operacionais"
        ),
        "Se uma empresa lucra gerando acidentes ou poluição fora do balanço, esse lucro mascara custos suportados pela sociedade.",
        "A crítica aponta omissão de externalidades e conflito distributivo, propondo uma contabilidade socialmente emancipatória.",
        "Uma companhia bate recorde de lucro reduzindo manutenção de segurança, transferindo acidentes para o sistema público."
    ),

    // 13. Teoria dos Custos de Transação
    FlashcardItem(37, 13, "Teoria dos Custos de Transação", TheoryCluster.ECONOMY_CONTRACTS,
        "Segundo Ronald Coase (1937), por que existem empresas em vez de tudo ser contratado no mercado?",
        "Porque usar o mercado gera custos de transação que podem ser menores dentro da firma",
        listOf(
            "Porque o governo proíbe contratos entre duas empresas independentes",
            "Porque produzir internamente nunca possui custos administrativos",
            "Porque o mercado não utiliza preços nem contratos escritos"
        ),
        "Buscar parceiros, negociar e fiscalizar acordos no mercado custa caro; internalizar atividades reduz essas fricções.",
        "Essa é a lógica econômica da decisão estratégica 'Fazer ou Comprar' (Make or Buy).",
        "É mais eficiente manter equipe contábil própria para rotinas diárias do que licitar fornecedores avulsos todo dia."
    ),
    FlashcardItem(38, 13, "Teoria dos Custos de Transação", TheoryCluster.ECONOMY_CONTRACTS,
        "Quando um ativo possui alta 'especificidade' (Williamson), qual estrutura tende a ser preferida?",
        "Integração vertical (produzir internamente) ou contratos de longo prazo com rígido controle",
        listOf(
            "Compra avulsa no mercado spot sem nenhum contrato escrito",
            "Troca semanal de fornecedor apenas pelo menor preço imediato",
            "Eliminação total da auditoria e dos controles de custos"
        ),
        "Ativos altamente específicos não têm uso alternativo fácil, elevando o risco de oportunismo pós-contratual (hold-up).",
        "Lembre dos 3 atributos da transação em Williamson: Especificidade dos ativos, Incerteza e Frequência.",
        "Uma montadora fabrica internamente um motor exclusivo para não ficar refém de um único fornecedor oportunista."
    ),
    FlashcardItem(39, 13, "Teoria dos Custos de Transação", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é a diferença entre custos de transação ex-ante e custos ex-post?",
        "Ex-ante ocorrem antes do contrato (negociar/redigir); ex-post ocorrem depois (monitorar/disputar)",
        listOf(
            "Ex-ante são custos de matéria-prima; ex-post são impostos sobre vendas",
            "Ex-ante são lucros futuros; ex-post são dividendos já distribuídos",
            "Ambos ocorrem exclusivamente após o encerramento judicial da empresa"
        ),
        "Como os contratos são incompletos (racionalidade limitada), há custos tanto para desenhá-los quanto para garantir sua execução.",
        "Não confunda custos de transação com custos fabris diretos; trata-se do custo de coordenar e proteger a troca.",
        "Pagar consultores para redigir contrato complexo é ex-ante; auditar faturas e renegociar falhas depois é ex-post."
    ),

    // 14. Teoria da Dependência de Recursos
    FlashcardItem(40, 14, "Teoria da Dependência de Recursos", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Qual é a tese central de Pfeffer & Salancik (1978) na Dependência de Recursos?",
        "Quem controla recursos críticos externos de que a empresa precisa exerce poder sobre ela",
        listOf(
            "Toda organização é totalmente autossuficiente e isolada do ambiente",
            "Empresas mudam suas práticas apenas por modismo sem motivo econômico",
            "Recursos internos sempre valem menos que opiniões de jornais locais"
        ),
        "Para sobreviver, organizações dependem de capital, insumos, talentos e licenças externos, ajustando-se às exigências de quem os detém.",
        "Diferencie da Teoria Institucional: na Dependência de Recursos o motor é poder e acesso material a recursos vitais.",
        "Se um banco estrangeiro financia 70% da expansão, a empresa adota rapidamente relatórios exigidos por esse banco."
    ),
    FlashcardItem(41, 14, "Teoria da Dependência de Recursos", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Como as organizações reduzem a vulnerabilidade diante de fornecedores ou financiadores críticos?",
        "Por alianças, fusões, diversificação de fontes e conselhos interligados (board interlocking)",
        listOf(
            "Rompendo contratos com todos os credores e ocultando demonstrações",
            "Ignorando exigências de auditoria feitas por fundos de investimento",
            "Proibindo a participação de conselheiros independentes na empresa"
        ),
        "Empresas gerenciam ativamente sua dependência externa criando laços formais ou adaptando sua governança.",
        "'Board interlocking' ocorre quando conselheiros participam de múltiplos conselhos, facilitando acesso a informação e recursos.",
        "Uma exportadora firma parceria de longo prazo e convida especialista do setor financeiro para seu conselho."
    ),
    FlashcardItem(42, 14, "Teoria da Dependência de Recursos", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Como essa teoria explica a melhoria da transparência contábil em empresas que buscam capital externo?",
        "Adotam padrões mais rigorosos porque dependem da aprovação de investidores e credores",
        listOf(
            "Porque não existe nenhuma relação entre captação de recursos e contabilidade",
            "Porque fundos de investimento preferem empresas sem auditoria externa",
            "Porque relatórios detalhados reduzem a necessidade de capital de giro"
        ),
        "A informação contábil confiável funciona como condição prática para destravar linhas de crédito e aportes.",
        "Não é apenas cumprimento passivo da lei: é estratégia de sobrevivência para garantir fluxo de recursos.",
        "Uma startup implanta auditoria IFRS antes de captar recursos com um grande fundo internacional."
    ),

    // 15. Teoria Comportamental
    FlashcardItem(43, 15, "Teoria Comportamental", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "O que significa 'racionalidade limitada' segundo Herbert Simon (1955)?",
        "Decisores têm limites de tempo, atenção e cálculo, não otimizando tudo perfeitamente",
        listOf(
            "Gestores agem de forma puramente aleatória sem usar nenhuma lógica",
            "Contadores e executivos processam dados infinitos sem nenhum esforço",
            "Apenas máquinas industriais sofrem restrições de capacidade produtiva"
        ),
        "O ser humano é intencionalmente racional, mas restrito cognitivamente diante de ambientes complexos.",
        "Racionalidade limitada NÃO significa irracionalidade total; significa decidir sob restrições reais.",
        "Um comprador analisa 4 indicadores-chave de fornecedores em vez de calcular centenas de cenários probabilísticos."
    ),
    FlashcardItem(44, 15, "Teoria Comportamental", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "O que descreve o conceito de 'satisficing' na Teoria Comportamental?",
        "Escolher a primeira opção boa o suficiente que atende à meta, em vez da ótima absoluta",
        listOf(
            "Maximizar matematicamente o lucro com informação perfeita e custo zero",
            "Ignorar qualquer meta orçamentária definida pela controladoria",
            "Aumentar o preço de venda até perder todos os clientes"
        ),
        "Diante do custo de buscar todas as alternativas possíveis, o gestor para quando encontra solução satisfatória (satisfy + suffice).",
        "Contraste clássico em prova: Maximização perfeita (economia clássica) vs. Satisficing (Teoria Comportamental).",
        "Um gerente encontra um plano que corta os 10% de custo pedidos pela diretoria e encerra a busca."
    ),
    FlashcardItem(45, 15, "Teoria Comportamental", TheoryCluster.ORGANIZATION_BEHAVIOR,
        "Como o viés de 'ancoragem' (Kahneman & Tversky) afeta julgamentos em Auditoria e Contabilidade?",
        "O profissional se prende a um valor inicial (ex.: ano anterior) e ajusta pouco diante de novos riscos",
        listOf(
            "O auditor sempre descarta dados históricos e inventa estimativas novas",
            "O analista lê apenas notas sobre ativos fixos navais e portuários",
            "O contador calcula todas as provisões sem consultar períodos anteriores"
        ),
        "Heurísticas e vieses cognitivos — além da sobrecarga informacional — distorcem estimativas e análises contábeis.",
        "Ancoragem não tem relação com navios; é o atalho mental de ficar preso ao primeiro número visto.",
        "Um auditor mantém a provisão de inadimplência perto de 2% do ano passado mesmo após alta forte nos atrasos."
    )
)
