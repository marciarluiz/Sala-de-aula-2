# Atividade 1 — Engenharia de Requisitos

## Estudo de Caso 1 — Conecta Campus

### 1. Concepção

O sistema atual concentra serviços em lugares diferentes e é lento e difícil de usar. O Conecta Campus pretende reunir as informações acadêmicas em um só lugar. O objetivo principal é permitir que alunos, professores e coordenação consultem e publiquem informações de acordo com o seu perfil.

### 2. Elicitação

Os principais stakeholders são alunos, professores, coordenação, equipe de TI e a direção da universidade. Os alunos precisam consultar notas, horários e avisos; professores precisam publicar materiais e comunicados; a coordenação divulga eventos; TI cuida do acesso e da disponibilidade; a direção define prioridades e regras.

Eu faria entrevistas com representantes de cada grupo para entender as tarefas e os problemas que encontram hoje. Também usaria questionários com alunos e professores, porque há muitos usuários e assim dá para perceber quais necessidades aparecem com mais frequência. Uma observação do uso do sistema atual ajudaria a localizar etapas lentas ou confusas.

### 3. Análise e modelagem

**Requisitos funcionais**

- **RF01:** O sistema deve permitir que o aluno autenticado consulte suas notas.
- **RF02:** O sistema deve permitir que o aluno autenticado consulte seu horário de aulas.
- **RF03:** O sistema deve permitir que a coordenação publique avisos e eventos acadêmicos.
- **RF04:** O sistema deve permitir que o professor publique materiais e comunicados para suas turmas.
- **RF05:** O sistema deve mostrar os avisos disponíveis para o usuário depois que ele entrar.

**Requisitos não funcionais**

- **RNF01:** As páginas de consulta devem carregar em até 3 segundos em 95% das solicitações, com até 500 usuários simultâneos.
- **RNF02:** As áreas acadêmicas devem exigir autenticação, e cada aluno só pode consultar as próprias notas.
- **RNF03:** As telas principais devem funcionar em celulares e computadores sem exigir rolagem horizontal em largura de 360 pixels.

### 4. Negociação (MoSCoW)

- **Must have:** login; consulta de notas e horários; publicação e consulta de avisos; área do professor para materiais. Sem isso, as necessidades centrais dos grupos não são atendidas.
- **Should have:** filtros por turma e categoria nos avisos. Ajudam a encontrar informação, mas a primeira versão pode funcionar sem eles.
- **Could have:** personalização de notificações por assunto e uma busca geral. São úteis se houver tempo depois das funções principais.
- **Won't have nesta versão:** chat entre alunos e professores. A própria equipe apontou que pode atrasar a primeira entrega; pode ser reavaliado depois de validar a plataforma básica.

### 5. Especificação

- **RNF01 — Desempenho:** 95% das consultas de notas, horários e avisos devem responder em até 3 segundos sob 500 sessões simultâneas. **Teste:** executar teste de carga e medir o tempo de resposta.
- **RNF02 — Segurança:** páginas com dados acadêmicos devem redirecionar usuários não autenticados ao login; um aluno não pode abrir notas de outro aluno. **Teste:** tentar acessar as páginas sem login e com uma conta diferente.
- **RNF03 — Compatibilidade:** as telas principais devem ser utilizáveis em navegadores atuais de computador e celular, em larguras de 360 px a 1920 px. **Teste:** executar testes de interface nos tamanhos definidos e verificar navegação e ausência de rolagem horizontal.

### 6. Validação

Eu apresentaria um protótipo navegável para alunos, professores e coordenação e pediria que cada grupo realizasse tarefas comuns, como consultar notas ou publicar um aviso. Isso mostra se as telas e os requisitos correspondem ao uso real. Também faria uma revisão conjunta dos requisitos com representantes dos grupos e a equipe técnica, conferindo item por item, esclarecendo termos vagos e registrando divergências antes do desenvolvimento.

## Estudo de Caso 2 — PetCare

### 1. Elicitação e stakeholders

Os stakeholders são os tutores, veterinários, recepção, gerência e equipe que desenvolverá e manterá o sistema. Tutores precisam marcar consultas pelo celular e receber lembretes. Veterinários precisam consultar o histórico e registrar diagnósticos, tratamentos e medicamentos. A recepção controla horários, confirma e cancela consultas. A gerência acompanha a quantidade de atendimentos. A equipe técnica precisa conhecer integrações, segurança e operação.

Eu faria entrevistas com veterinários e recepcionistas para mapear como consulta, prontuário e agenda funcionam hoje. Também faria uma oficina com representantes dos quatro grupos para priorizar o que deve entrar em quatro meses. A observação de um turno na recepção ajudaria a entender os casos de remarcação, cancelamento e encaixe.

### 2. Análise e especificação de requisitos

**Requisitos funcionais**

- **RF01:** O tutor deve poder consultar horários disponíveis e solicitar uma consulta pelo celular.
- **RF02:** A recepção deve poder confirmar, remarcar e cancelar consultas.
- **RF03:** O veterinário deve consultar o histórico clínico do animal e registrar diagnóstico, tratamento e medicamentos.
- **RF04:** O sistema deve enviar lembretes de vacinação ao tutor com a data e a identificação do animal.
- **RF05:** A gerência deve consultar a quantidade de atendimentos por período.

**Requisitos não funcionais**

- **RNF01:** 95% das consultas à agenda devem carregar em até 3 segundos com 100 usuários simultâneos. **Verificação:** teste de carga.
- **RNF02:** Somente usuários autenticados e autorizados podem acessar dados clínicos; toda alteração de prontuário deve registrar usuário, data e hora. **Verificação:** testes de permissão e auditoria.
- **RNF03:** O fluxo de agendamento deve poder ser concluído em até 5 telas num celular com largura de 360 px. **Verificação:** teste de usabilidade com tutores.

### 3. Negociação com MoSCoW

- **Must:** cadastro de tutores e animais, agenda, solicitação e controle de consultas, prontuário, registros de consulta e lembretes de vacinação. Essas funções resolvem os problemas de agenda e histórico que motivaram o projeto.
- **Should:** relatórios básicos de atendimentos para a gerência. São necessários para acompanhar o serviço, mas podem começar com filtros simples por período.
- **Could:** pagamento no aplicativo e chat com o veterinário. São úteis, porém exigem mais decisões sobre integração, disponibilidade e suporte.
- **Won't na primeira versão:** publicação de fotos dos animais. Não resolve os problemas principais e aumenta o trabalho de armazenamento e moderação. Pagamentos e chat também ficam fora caso o prazo de quatro meses fique apertado; podem ser planejados para uma versão posterior.

### 4. Requisitos não funcionais mensuráveis

- **RNF01 — Desempenho:** 95% das buscas de horários e históricos devem responder em até 3 segundos, com até 100 usuários simultâneos. **Teste:** carga automatizada com 100 sessões e medição dos tempos.
- **RNF02 — Segurança:** acesso ao prontuário exige login e perfil autorizado; o sistema registra quem alterou cada informação. **Teste:** tentar acessar com perfis de tutor, recepção e veterinário e conferir o registro de auditoria.
- **RNF03 — Usabilidade móvel:** um tutor deve conseguir solicitar uma consulta em até 5 telas, usando um celular de 360 px de largura. **Teste:** observar pelo menos cinco tutores executando a tarefa e registrar conclusão e número de telas.

### 5. Validação dos requisitos

Faria uma revisão dos requisitos com tutores, recepção, veterinários e gerência, confirmando que cada item representa uma necessidade real e que ninguém ficou sem voz. Também testaria um protótipo com tarefas concretas, como marcar uma consulta e registrar uma vacina. As dúvidas e falhas observadas seriam anotadas e usadas para corrigir os requisitos antes da programação.

### 6. Desafio — cinco funcionalidades prioritárias

1. **Cadastro de tutores e animais:** permite associar cada atendimento ao tutor e ao animal certo. Beneficia recepção, veterinários e tutores. É a base para agenda e histórico.
2. **Agendamento e controle da agenda:** atende tutores e recepção, substituindo parte das ligações e conversas dispersas. Evita horários duplicados e organiza a rotina da clínica.
3. **Confirmação, remarcação e cancelamento:** beneficia a recepção e reduz informação desencontrada sobre os horários. É importante para manter a agenda atualizada.
4. **Histórico clínico e registro de consultas:** atende principalmente veterinários, mas também melhora a continuidade do cuidado do animal. Resolve a dificuldade de procurar fichas e arquivos separados.
5. **Lembretes de vacinação:** atende tutores e ajuda a clínica a acompanhar os cuidados preventivos. Pode ser feito junto ao cadastro do animal e às datas registradas.

Relatórios ficam para a etapa seguinte, porque podem ser calculados a partir dos registros de consulta já feitos. Pagamentos e chat exigem mais integração e suporte, então adiá-los pode atrasar menos a entrega inicial. A área de fotos tem menor prioridade para o objetivo do sistema. O risco de adiar relatórios é a gerência ter menos indicadores no começo; o risco de adiar pagamento e chat é o tutor ainda precisar usar outros canais para essas tarefas.

