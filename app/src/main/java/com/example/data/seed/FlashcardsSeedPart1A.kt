package com.example.data.seed

import com.example.data.model.FlashcardItem
import com.example.data.model.TheoryCluster

internal val flashcardsPart1A = listOf(
    // 1. Teoria Positiva da Contabilidade
    FlashcardItem(1, 1, "Teoria Positiva da Contabilidade", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é o foco da Teoria Positiva em comparação à abordagem Normativa?",
        "Explicar e prever como os gestores escolhem práticas contábeis na realidade",
        listOf(
            "Prescrever qual método de avaliação é moralmente ideal no balanço",
            "Exigir que todas as empresas publiquem relatórios otimistas",
            "Eliminar o julgamento profissional usando apenas regras fiscais"
        ),
        "A Teoria Positiva (Watts & Zimmerman) observa fatos reais para explicar e prever escolhas contábeis, ao contrário da normativa que diz o que 'deveria' ser feito.",
        "'Positiva' não significa 'otimista' nem 'obrigatória pelo fisco'; confundi-la com prescrever regras ideais é o erro típico da abordagem normativa.",
        "Pesquisadores analisam por que diretores escolheram depreciação linear na prática em vez de discutir qual método seria perfeito no papel."
    ),
    FlashcardItem(2, 1, "Teoria Positiva da Contabilidade", TheoryCluster.ECONOMY_CONTRACTS,
        "Quais são as 3 hipóteses clássicas que explicam escolhas contábeis na Teoria Positiva?",
        "Plano de Bônus, Grau de Endividamento (covenants) e Custos Políticos",
        listOf(
            "Isomorfismo Coercitivo, Mimético e Normativo",
            "Significação, Dominação e Legitimação",
            "Poder, Legitimidade e Urgência dos stakeholders"
        ),
        "Watts & Zimmerman formularam essas três hipóteses ligando escolhas contábeis a remuneração executiva, cláusulas de dívida e visibilidade política.",
        "As outras opções pertencem à Teoria Institucional (isomorfismo), Teoria da Estruturação (Giddens) e Teoria dos Stakeholders (saliência).",
        "Quando o bônus depende do lucro anual, o gestor tende a antecipar receitas permitidas para elevar o lucro reportado."
    ),
    FlashcardItem(3, 1, "Teoria Positiva da Contabilidade", TheoryCluster.ECONOMY_CONTRACTS,
        "Segundo a hipótese dos Custos Políticos, o que uma gigante muito lucrativa tende a fazer no balanço?",
        "Adotar critérios que reduzam ou posterguem o lucro reportado para evitar escrutínio estatal",
        listOf(
            "Inflar o lucro líquido ao máximo para atrair atenção do regulador",
            "Parar de publicar demonstrações financeiras auditadas",
            "Substituir o balanço patrimonial por relatórios apenas ambientais"
        ),
        "Empresas muito grandes e visíveis temem novos tributos ou regulação se exibirem lucros extraordinários, escolhendo práticas mais conservadoras.",
        "Bônus e endividamento costumam puxar o lucro para cima, mas custos políticos atuam na direção contrária (reduzindo o lucro exibido).",
        "Uma grande petrolífera antecipa provisões conservadoras para não aparentar 'lucro excessivo' diante de debates tributários."
    ),

    // 2. Teoria da Agência
    FlashcardItem(4, 2, "Teoria da Agência", TheoryCluster.ECONOMY_CONTRACTS,
        "Na Teoria da Agência (Jensen & Meckling), quem são o Principal e o Agente?",
        "Principal é quem delega (ex.: acionista) e Agente é quem executa a gestão (ex.: diretor)",
        listOf(
            "Principal é o governo regulador e Agente é o auditor externo",
            "Principal é o gerente de fábrica e Agente é o acionista controlador",
            "Principal é o cliente final e Agente é o fornecedor de insumos"
        ),
        "A relação de agência ocorre quando o proprietário (Principal) contrata e delega poder decisório a um administrador (Agente).",
        "Inverter os papéis ou confundir com relação cliente-fornecedor (Custos de Transação) é uma pegadinha frequente.",
        "Os sócios de uma S.A. (Principal) contratam um CEO (Agente) para comandar as operações diárias."
    ),
    FlashcardItem(5, 2, "Teoria da Agência", TheoryCluster.ECONOMY_CONTRACTS,
        "Quais são os 3 componentes dos custos de agência?",
        "Monitoramento, vinculação contratual (bonding) e perda residual",
        listOf(
            "Custos ex-ante de busca, especificidade de ativos e frequência",
            "Custos proprietários de divulgação, litígio e tributação",
            "Custos fixos fabris, despesas comerciais e custo-padrão"
        ),
        "Para conter o oportunismo, o principal monitora, o agente dá garantias (bonding) e ainda resta a perda residual pela divergência remanescente.",
        "Especificidade de ativos pertence aos Custos de Transação; custos proprietários pertencem à Teoria da Divulgação.",
        "Contratar auditoria independente é custo de monitoramento; o diretor assinar cláusulas restritivas de transparência é bonding."
    ),
    FlashcardItem(6, 2, "Teoria da Agência", TheoryCluster.ECONOMY_CONTRACTS,
        "Qual é a função estratégica da Contabilidade na Teoria da Agência?",
        "Fornecer métricas auditáveis para monitorar o agente e embasar contratos de incentivo",
        listOf(
            "Garantir que o gestor nunca tenha autonomia decisória na empresa",
            "Substituir o conselho de administração nas decisões comerciais",
            "Eliminar a necessidade de contratos formais entre sócios e diretores"
        ),
        "Números contábeis verificáveis reduzem a assimetria dentro do contrato, permitindo avaliar metas e limitar desvios do gestor.",
        "A contabilidade não elimina o conflito por mágica nem substitui a gestão; ela reduz os custos de monitoramento e alinhamento.",
        "O contrato vincula o bônus do executivo ao lucro líquido auditado e ao retorno sobre o patrimônio."
    ),

    // 3. Teoria da Sinalização
    FlashcardItem(7, 3, "Teoria da Sinalização", TheoryCluster.ECONOMY_CONTRACTS,
        "O que torna um sinal econômico realmente crível para o mercado?",
        "Ter um custo elevado ou difícil de ser imitado por empresas de baixa qualidade",
        listOf(
            "Ser gratuito e repetido em campanhas publicitárias",
            "Ser mantido em sigilo apenas entre os diretores internos",
            "Ser exigido igualmente por lei para todas as companhias"
        ),
        "Na teoria de Spence, apenas sinais custosos separam boas empresas das ruins; se fosse grátis ou obrigatório a todos, não diferenciaria ninguém.",
        "Promessas baratas ('cheap talk') não convencem investidores racionais, e obrigações legais universais não funcionam como diferencial voluntário.",
        "Contratar uma auditoria Big Four custa caro e sinaliza confiança que empresas frágeis evitam pagar."
    ),
    FlashcardItem(8, 3, "Teoria da Sinalização", TheoryCluster.ECONOMY_CONTRACTS,
        "Por que a distribuição consistente de dividendos funciona como sinalização?",
        "Porque só empresas com geração de caixa real sustentam pagamentos recorrentes aos sócios",
        listOf(
            "Porque pagar dividendos aumenta automaticamente o ativo imobilizado",
            "Porque dividendos dispensam a empresa de elaborar o Balanço Patrimonial",
            "Porque o pagamento de dividendos esconde prejuízos do fisco"
        ),
        "Como dinheiro em caixa não pode ser facilmente fabricado no papel, manter dividendos estáveis sinaliza solidez futura.",
        "Não confunda sinalização (ação voluntária custosa para enviar pista positiva) com simples redução de patrimônio sem significado informativo.",
        "Mesmo em ano desafiador, uma empresa sólida mantém seu dividendo por ação e o mercado interpreta como confiança nos fluxos futuros."
    ),
    FlashcardItem(9, 3, "Teoria da Sinalização", TheoryCluster.ECONOMY_CONTRACTS,
        "Como a divulgação voluntária detalhada atua segundo a Teoria da Sinalização?",
        "Diferencia a empresa transparente de concorrentes que preferem omitir fragilidades",
        listOf(
            "Impede os acionistas minoritários de votarem nas assembleias",
            "Aumenta a assimetria informacional para confundir credores",
            "Substitui a assinatura do contador responsável nas demonstrações"
        ),
        "Abrir informações úteis além do piso legal mostra segurança da administração e reduz o risco percebido pelo mercado.",
        "Ao contrário de esconder dados para confundir, sinalizar busca exatamente reduzir a desconfiança externa.",
        "Uma companhia divulga projeções auditadas de fluxo de caixa por segmento e consegue emitir debêntures com juros menores."
    ),

    // 4. Teoria dos Stakeholders
    FlashcardItem(10, 4, "Teoria dos Stakeholders", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Quem são os 'stakeholders' segundo R. Edward Freeman (1984)?",
        "Todos os grupos que podem afetar ou ser afetados pelos objetivos da organização",
        listOf(
            "Exclusivamente os acionistas majoritários com direito a voto",
            "Apenas os auditores independentes e órgãos da Receita Federal",
            "Somente os executivos que recebem bônus por desempenho"
        ),
        "A teoria amplia o foco empresarial para incluir empregados, clientes, fornecedores, governo, credores e comunidade local.",
        "Pegadinha clássica: 'Shareholders' são apenas os acionistas; 'Stakeholders' abrangem todas as partes interessadas.",
        "Ao planejar fechar uma fábrica, a diretoria analisa impactos sobre trabalhadores, fornecedores locais e prefeitura."
    ),
    FlashcardItem(11, 4, "Teoria dos Stakeholders", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Quais 3 atributos definem a prioridade (saliência) de um stakeholder em Mitchell et al. (1997)?",
        "Poder, Legitimidade e Urgência",
        listOf(
            "Liquidez, Solvência e Rentabilidade",
            "Significação, Dominação e Legitimação",
            "Coerção, Mimetismo e Profissionalismo"
        ),
        "Quanto mais desses três atributos (P-L-U) um grupo reúne simultaneamente, maior é sua saliência perante os gestores.",
        "Significação/Dominação/Legitimação são da Estruturação; Coerção/Mimetismo são do Isomorfismo Institucional.",
        "Um sindicato em greve que paralisa operações tem poder, legitimidade e urgência, recebendo atenção imediata."
    ),
    FlashcardItem(12, 4, "Teoria dos Stakeholders", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Qual demonstração contábil brasileira reflete diretamente a lógica dos Stakeholders?",
        "A Demonstração do Valor Adicionado (DVA), ao mostrar a riqueza distribuída a vários grupos",
        listOf(
            "Apenas o controle interno de almoxarifado e estoques",
            "Somente o livro de registro de atas dos acionistas",
            "O cálculo isolado do lucro por ação ordinária"
        ),
        "A DVA evidencia quanto da riqueza gerada foi destinado a pessoal, impostos, financiadores e sócios.",
        "O lucro por ação olha só para o acionista (riqueza dos acionistas), enquanto a DVA evidencia múltiplos destinatários.",
        "Na DVA, estudantes e comunidade visualizam quanto a companhia gerou em salários, tributos e juros, além dos dividendos."
    ),

    // 5. Teoria da Legitimidade
    FlashcardItem(13, 5, "Teoria da Legitimidade", TheoryCluster.SOCIETY_INSTITUTIONS,
        "O que representa o 'contrato social' na Teoria da Legitimidade?",
        "Um pacto implícito em que a empresa mantém licença para operar se respeitar valores sociais",
        listOf(
            "Um contrato registrado em cartório entre sócios fundadores",
            "Um acordo salarial assinado exclusivamente no Ministério do Trabalho",
            "Uma cláusula de dívida bancária com garantia hipotecária"
        ),
        "A sobrevivência organizacional exige congruência percebida entre a atuação da empresa e as expectativas normativas da sociedade.",
        "Não se trata de contrato jurídico formal nem de covenant bancário, mas de aceitação social contínua.",
        "Mesmo sem violar lei escrita, uma empresa sofre boicotes se a sociedade julgar sua prática poluente ou antiética."
    ),
    FlashcardItem(14, 5, "Teoria da Legitimidade", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Quando ocorre uma 'lacuna de legitimidade' (legitimacy gap), como as empresas costumam reagir?",
        "Ampliam relatórios sociais e ambientais para explicar ações e reparar sua imagem pública",
        listOf(
            "Excluem todas as notas explicativas para evitar leituras críticas",
            "Trocam o regime de competência pelo regime de caixa fiscal",
            "Aumentam os bônus da diretoria para sinalizar poder de mercado"
        ),
        "Quando há choque entre prática empresarial e expectativa social, o disclosure socioambiental é usado para ganhar, manter ou reparar legitimidade.",
        "Na Legitimidade o foco é a sociedade em sentido amplo; na dos Stakeholders, grupos específicos com poder/urgência.",
        "Após um vazamento ambiental, uma petrolífera publica extensos relatórios ESG com metas de recuperação da área."
    ),
    FlashcardItem(15, 5, "Teoria da Legitimidade", TheoryCluster.SOCIETY_INSTITUTIONS,
        "Qual a diferença entre legitimação substantiva e legitimação simbólica?",
        "Substantiva muda práticas reais da operação; simbólica muda apenas o discurso ou aparência",
        listOf(
            "Substantiva é proibida pelas normas IFRS; simbólica é obrigatória",
            "Substantiva ocorre em bancos; simbólica ocorre apenas no setor público",
            "Substantiva reduz receitas; simbólica aumenta o passivo circulante"
        ),
        "Mudanças reais exigem investimento e transformação operacional; ações simbólicas buscam acalmar percepções sem alterar a essência.",
        "Relatórios bonitos sem redução efetiva de danos configuram legitimação meramente simbólica (greenwashing).",
        "Instalar filtros reais e reduzir emissões é substantivo; estampar fotos ecológicas sem mudar processos é simbólico."
    )
)
