# Atividade 1 — Engenharia de Requisitos

---

# Estudo de Caso 1 — Conecta Campus

## 1. Concepção

**Problema:** os serviços acadêmicos da universidade (notas, horários, avisos, materiais, eventos) estão dispersos e o sistema atual é lento e difícil de usar, o que prejudica o acesso à informação por alunos, professores e coordenação.

**Objetivo principal:** centralizar os serviços acadêmicos em uma única plataforma segura, rápida e fácil de usar, permitindo que alunos consultem informações, professores publiquem conteúdos e a coordenação divulgue eventos e comunicados, com acesso restrito a usuários autenticados.

## 2. Elicitação

**Stakeholders principais**
- **Alunos:** usuários finais; consultam notas, horários e avisos.
- **Professores:** publicam materiais e comunicados.
- **Coordenação:** divulga eventos e informações acadêmicas.
- **Universidade/Direção:** patrocinadora; exige autenticação e segurança dos dados.
- **Equipe de TI/desenvolvimento:** constrói, mantém e opera o sistema.
- **Secretaria acadêmica:** fonte e responsável pelos dados de notas e horários.

**Técnicas de elicitação**
1. **Entrevistas:** conversas individuais ou em pequenos grupos com representantes de cada perfil (alunos, professores, coordenação) para entender rotinas, dores e prioridades. Aplicação: roteiro de perguntas abertas, como "o que mais dificulta no sistema atual?", com registro das respostas.
2. **Questionários/pesquisas:** formulário online para muitos alunos e professores, que alcança grande quantidade de usuários e mostra quais funcionalidades são mais desejadas. Aplicação: perguntas objetivas e de escala sobre uso, dificuldades e prioridades.
3. **Observação do sistema atual (análise de uso):** acompanhar usuários usando o sistema antigo para identificar lentidão e pontos confusos. *(Complementar.)*
4. **Workshop/reunião (JAD) com os grupos:** reúne os envolvidos para alinhar necessidades e resolver conflitos, como a discussão sobre o chat.

## 3. Análise e modelagem

**Requisitos funcionais**
| ID | Descrição |
|---|---|
| RF01 | O sistema deve permitir que o usuário se autentique com login e senha antes de acessar as informações acadêmicas. |
| RF02 | O sistema deve permitir que o aluno consulte suas notas. |
| RF03 | O sistema deve permitir que o aluno consulte seus horários de aula. |
| RF04 | O sistema deve enviar/exibir avisos aos alunos (notificações). |
| RF05 | O sistema deve permitir que o professor publique materiais de aula. |
| RF06 | O sistema deve permitir que o professor publique comunicados para suas turmas. |
| RF07 | O sistema deve permitir que a coordenação divulgue eventos e informações acadêmicas. |

**Requisitos não funcionais**
| ID | Descrição |
|---|---|
| RNF01 | **Desempenho:** as telas de consulta devem carregar em até 3 segundos em condições normais de uso. |
| RNF02 | **Segurança:** os dados acadêmicos só podem ser acessados por usuários autenticados, e as senhas devem ser armazenadas criptografadas. |
| RNF03 | **Usabilidade:** um aluno novo deve conseguir consultar suas notas em até 3 cliques, sem treinamento. |
| RNF04 | **Disponibilidade:** o sistema deve estar disponível 99% do tempo no período letivo. |

## 4. Negociação — MoSCoW

| Classificação | Funcionalidades | Justificativa |
|---|---|---|
| **Must have** | Autenticação (RF01); consulta de notas (RF02) e horários (RF03); avisos (RF04); publicação de materiais e comunicados (RF05/RF06) | Atendem às necessidades centrais e à exigência de segurança da universidade. Sem elas o sistema não cumpre seu objetivo. |
| **Should have** | Divulgação de eventos pela coordenação (RF07); desempenho otimizado | Importantes para a coordenação e para a satisfação dos alunos, mas o sistema funciona sem eles na primeira versão. |
| **Could have** | Filtros e busca avançada de avisos, tema escuro, calendário integrado | Melhoram a experiência, mas não são essenciais. |
| **Won't have (nesta versão)** | **Chat entre alunos e professores** | Aumenta a complexidade (tempo real, moderação, armazenamento), pode atrasar a primeira versão e não é consenso entre os envolvidos. Fica para uma versão futura. |

## 5. Especificação — requisitos não funcionais mensuráveis

A frase "rápido, seguro e fácil de usar" foi transformada em:

| ID | Requisito | Como testar |
|---|---|---|
| RNF01 | **Rápido:** 95% das consultas de notas e horários devem ser exibidas em até 3 segundos com 500 usuários simultâneos. | Teste de carga (ex.: JMeter) medindo o tempo de resposta. |
| RNF02 | **Seguro:** 100% dos acessos a dados acadêmicos exigem autenticação; sessões inativas expiram em 15 minutos; senhas armazenadas com hash. | Testes de acesso sem login (deve ser negado), teste de expiração de sessão e inspeção do banco de dados. |
| RNF03 | **Fácil de usar:** pelo menos 90% dos usuários de teste devem conseguir consultar uma nota em até 1 minuto, sem ajuda. | Teste de usabilidade com amostra de alunos e professores, com cronometragem e questionário (SUS ≥ 70). |

## 6. Validação

1. **Revisão/inspeção de requisitos com os stakeholders:** apresentar o documento de requisitos a alunos, professores e coordenação em reunião e coletar correções e aprovação formal. Verifica se os requisitos estão corretos, completos e sem conflito.
2. **Prototipação:** criar protótipos de telas (Figma ou similar) para que os usuários naveguem e opinem antes do desenvolvimento. Revela falhas de entendimento e problemas de usabilidade cedo e a baixo custo.
3. **Testes de aceitação com critérios definidos (cenários de uso):** validar cada requisito com exemplos concretos, como "o aluno vê suas notas após o login".

---

# Estudo de Caso 2 — PetCare

## 1. Elicitação e stakeholders

| Stakeholder | Necessidades |
|---|---|
| **Tutores dos animais** | Marcar consultas pelo celular e receber lembretes de vacinação. |
| **Veterinários** | Consultar o histórico do animal; registrar diagnósticos, tratamentos e medicamentos. |
| **Recepção** | Controlar horários disponíveis; confirmar ou cancelar consultas. |
| **Gerência** | Relatórios de quantidade de atendimentos. |
| **Proprietário (patrocinador)** | Sistema rápido, seguro e fácil de usar, entregue em 4 meses. |
| **Equipe de desenvolvimento** | Requisitos claros e viáveis dentro do prazo. |

**Técnicas de elicitação**
1. **Entrevistas** com recepção, veterinários, gerência e tutores. Justificativa: cada grupo tem uma rotina e necessidades diferentes, e a conversa direta aprofunda detalhes (que informações o veterinário precisa ver no histórico?).
2. **Observação (etnografia):** acompanhar a rotina de agendamento por telefone/WhatsApp e o uso das fichas em papel. Justificativa: mostra o processo real, com gargalos que as pessoas nem sempre percebem ou relatam.
3. **Análise de documentos:** estudar as fichas atuais de animais para definir os campos do cadastro/histórico.
4. **Questionário aos tutores:** pesquisa rápida para validar o interesse em funcionalidades como pagamento e chat.

## 2. Análise e especificação

**Requisitos funcionais**
| ID | Descrição |
|---|---|
| RF01 | O tutor deve poder agendar consultas pelo aplicativo no celular, escolhendo data e horário disponíveis. |
| RF02 | O sistema deve enviar lembretes de vacinação aos tutores (notificação ou mensagem) com antecedência configurável. |
| RF03 | O veterinário deve poder consultar o histórico completo do animal (consultas, vacinas, medicamentos). |
| RF04 | O veterinário deve poder registrar diagnóstico, tratamento e medicamentos de cada atendimento. |
| RF05 | A recepção deve poder visualizar horários disponíveis e confirmar ou cancelar consultas. |
| RF06 | O sistema deve gerar relatório de atendimentos por período para a gerência. |
| RF07 | O sistema deve manter cadastro de tutores e animais. |

**Requisitos não funcionais**
| ID | Descrição |
|---|---|
| RNF01 | **Desempenho:** 95% das telas devem responder em até 2 segundos. |
| RNF02 | **Segurança:** acesso por login com perfis (tutor, veterinário, recepção, gerência); dados trafegando via HTTPS e conforme a LGPD. |
| RNF03 | **Usabilidade:** o tutor deve conseguir agendar uma consulta em até 5 passos e menos de 2 minutos. |
| RNF04 | **Compatibilidade:** o aplicativo deve funcionar em Android e iOS recentes. |

## 3. Negociação — MoSCoW

| Classificação | Funcionalidades | Justificativa |
|---|---|---|
| **Must** | Cadastro de tutores/animais (RF07); agendamento pelo app (RF01); gestão de horários pela recepção (RF05); histórico e registro clínico (RF03/RF04) | Resolvem o problema central (agendamento desorganizado e histórico disperso) e geram valor imediato. |
| **Should** | Lembretes de vacinação (RF02); relatórios para a gerência (RF06) | Muito úteis e de implementação relativamente simples, mas a clínica opera sem eles na primeira versão. |
| **Could** | Painel de indicadores mais completo; histórico de vacinas em PDF | Desejáveis se sobrar tempo e orçamento. |
| **Won't (nesta versão)** | **Pagamento pelo app**, **chat com o veterinário**, **fotos dos animais** | Veja a justificativa abaixo. |

**Justificativas dos itens pedidos**
- **Pagamento pelo aplicativo:** exige integração com meios de pagamento, segurança reforçada (PCI/LGPD) e homologação, o que é pouco compatível com 4 meses. O pagamento presencial atual continua funcionando.
- **Chat com o veterinário:** exige comunicação em tempo real, regras de atendimento, moderação e disponibilidade do profissional. Agrega complexidade e carga de trabalho sem ser essencial.
- **Fotos dos animais:** funcionalidade social, de baixo impacto no atendimento e que exige armazenamento e moderação. Não resolve a dor principal.

## 4. Requisitos não funcionais mensuráveis

Transformação de "rápido, seguro e muito fácil de usar":

| ID | Requisito | Critério objetivo | Verificação |
|---|---|---|---|
| RNF01 | **Rápido** | 95% das requisições respondidas em até 2 s com 100 usuários simultâneos. | Teste de carga com ferramenta (JMeter/k6) e relatório de tempos. |
| RNF02 | **Seguro** | Autenticação obrigatória; senhas com hash (bcrypt); comunicação via HTTPS; veterinário vê só dados clínicos e tutor só seus animais; zero vulnerabilidades críticas (OWASP Top 10). | Testes de permissão por perfil, análise de vulnerabilidades e revisão do código. |
| RNF03 | **Muito fácil de usar** | 90% dos tutores agendam uma consulta em até 2 minutos, sem ajuda, em no máximo 5 telas. | Teste de usabilidade com 10 tutores reais, cronometragem e questionário de satisfação (SUS ≥ 75). |
| RNF04 | **Disponível** | 99% de disponibilidade mensal em horário comercial. | Monitoramento de uptime. |

## 5. Validação dos requisitos

1. **Revisão com os stakeholders (walkthrough/inspeção):** apresentar a especificação a tutores (representantes), veterinários, recepção, gerência e ao proprietário, e pedir confirmação item a item. Identifica **erros** (requisito mal entendido), **omissões** (algo esquecido, como cancelamento pelo tutor) e **divergências** (o proprietário quer "tudo", a equipe precisa priorizar).
2. **Protótipos de telas navegáveis:** o tutor "agenda" e o veterinário "registra" uma consulta no protótipo. Os usuários enxergam o resultado antes da codificação, o que revela problemas de fluxo e expectativas diferentes.
3. **Matriz de rastreabilidade e critérios de aceitação:** cada requisito tem um critério testável (ex.: "RF01 aceito quando o tutor agenda e a recepção visualiza em até 1 minuto"). Evita ambiguidades.
4. **Reunião de priorização com o proprietário:** confirma o escopo da versão 1 e o que ficará para depois.

## 6. Desafio — priorização da primeira versão (5 funcionalidades)

| # | Funcionalidade | Necessidade atendida | Beneficiados | Por que na versão 1 |
|---|---|---|---|---|
| 1 | **Cadastro de tutores e animais** | Base de dados única, substituindo fichas e arquivos separados. | Todos | Sem cadastro nenhuma outra funcionalidade funciona. |
| 2 | **Agendamento de consultas pelo app** | Marcar consultas pelo celular sem telefone/WhatsApp. | Tutores e recepção | É a dor mais visível e o diferencial para o cliente. |
| 3 | **Gestão de horários e confirmação/cancelamento** | Controlar a agenda e evitar conflitos. | Recepção e veterinários | Completa o ciclo do agendamento. |
| 4 | **Histórico clínico do animal** (consulta e registro de diagnósticos, tratamentos e medicamentos) | Encontrar rapidamente consultas, vacinas e medicamentos anteriores. | Veterinários e tutores | Melhora a qualidade e a rapidez do atendimento e elimina as fichas dispersas. |
| 5 | **Lembretes de vacinação** | Evitar atrasos nas vacinas e aumentar o retorno de clientes. | Tutores e clínica (receita) | Alto valor com baixo custo; fideliza o cliente. |

**Riscos de adiar as demais funcionalidades**
- **Relatórios da gerência:** a gerência continua com contagem manual, mas os dados já ficam armazenados e o relatório pode ser feito depois (risco baixo).
- **Pagamento pelo app:** o pagamento presencial continua; risco de menor conveniência e de a concorrência oferecer isso (risco médio).
- **Chat com o veterinário:** o contato por WhatsApp/telefone continua; risco de a clínica manter essa carga de atendimento informal (risco baixo).
- **Fotos dos animais:** pouco impacto no atendimento (risco muito baixo), com possível perda de engajamento.
- **Risco geral:** adiar itens pode gerar frustração do proprietário, o que pode ser mitigado com um *roadmap* claro para a versão 2.
