# Atividade 1 - Engenharia de Requisitos

## Estudo de caso 1 - Conecta Campus

### 1. Concepção

O problema é que o sistema atual da universidade é lento e difícil de usar. O objetivo do Conecta Campus é juntar os serviços acadêmicos em um só lugar, facilitando o acesso dos alunos as notas, horários e outras informações da universidade.

### 2. Elicitação

Os stakeholders são os alunos, professores, a coordenação e a própria universidade.

Eu faria entrevistas com alguns alunos e professores para entender as dificuldades que eles têm com o sistema atual. Também usaria questionários, porque assim conseguiria ter a opinião de uma quantidade maior de pessoas.

### 3. Análise e modelagem

**Requisitos funcionais**

- RF01 - Permitir que o usuário faça login.
- RF02 - Permitir que os alunos consultem suas notas e horários.
- RF03 - Enviar avisos para os alunos.
- RF04 - Permitir que os professores publiquem materiais e comunicados.
- RF05 - Permitir que a coordenação divulgue eventos e informações acadêmicas.
- RF06 - Permitir a troca de mensagens entre alunos e professores (futuramente).

**Requisitos não funcionais**

- RNF01 - As telas de notas e horários devem carregar em até 3 segundos, com 50 usuários acessando ao mesmo tempo.
- RNF02 - Apenas usuários logados e com permissão podem acessar os dados acadêmicos.
- RNF03 - O aluno deve conseguir consultar suas notas em até 1 minuto sem ajuda.

### 4. Negociação

- Must: login, consulta de notas e horários e publicação de materiais. São funções que precisam estar no sistema desde o começo.
- Should: avisos e comunicados, pois são importantes para manter os alunos informados.
- Could: divulgação de eventos pela coordenação, colocaria se desse tempo.
- Won't: chat entre alunos e professores, porque pode acabar atrasando a entrega do sistema. Deixaria para uma próxima versão.

A segurança dos dados também é algo que precisa ter desde a primeira versão.

### 5. Especificação

- Rápido: carregar as telas de notas e horários em até 3 segundos. Faria um teste com 50 usuários acessando ao mesmo tempo e verificaria o tempo.
- Seguro: não permitir que pessoas sem login ou sem permissão acessem os dados acadêmicos. Para testar tentaria acessar as notas de outro aluno e também acessar sem estar logado.
- Fácil de usar: conseguir consultar as notas em até 1 minuto sem ajuda. Faria um teste com alguns alunos e observaria se eles conseguem fazer isso dentro do tempo.

### 6. Validação

Faria uma reunião com os alunos, professores e a coordenação mostrando os requisitos que foram levantados, para ver se está de acordo com o que eles precisam.

Também faria um protótipo das principais telas do sistema, assim eles teriam uma ideia de como vai funcionar e poderiam dizer se falta alguma coisa antes de começar o desenvolvimento.

## Estudo de caso 2 - PetCare

### 1. Elicitação e stakeholders

- Tutores: querem marcar consultas pelo celular e receber lembretes das vacinas.
- Veterinários: precisam consultar e atualizar o histórico dos animais.
- Recepção: precisa organizar os horários, confirmar e cancelar consultas.
- Gerência e proprietário: querem acompanhar a quantidade de atendimentos e melhorar o funcionamento da clínica.

Usaria entrevistas para conversar com cada um e entender melhor o que eles precisam. Também usaria a observação, acompanhando como funciona o atendimento da clínica no dia a dia, porque tem coisas que as pessoas podem acabar esquecendo de falar durante uma entrevista.

### 2. Análise e especificação de requisitos

**Requisitos funcionais**

- RF01 - Permitir que os tutores agendem consultas nos horários disponíveis.
- RF02 - Permitir que a recepção gerencie os horários, confirme e cancele consultas.
- RF03 - Permitir que os veterinários consultem o histórico de cada animal.
- RF04 - Permitir que os veterinários registrem diagnósticos, tratamentos, vacinas e medicamentos.
- RF05 - Enviar lembretes de vacinação aos tutores de acordo com as datas cadastradas.
- RF06 - Permitir que a gerência consulte a quantidade de atendimentos por mês.

**Requisitos não funcionais**

- RNF01 - As telas de agenda e histórico devem carregar em até 3 segundos, com 20 usuários acessando ao mesmo tempo.
- RNF02 - Os usuários precisam fazer login e só podem acessar os dados permitidos para seu perfil.
- RNF03 - O tutor deve conseguir marcar uma consulta pelo celular em até 2 minutos sem ajuda.

### 3. Negociação com MoSCoW

- Must: agendamento, controle da agenda, consulta e atualização do histórico e lembretes de vacinação.
- Should: relatórios de atendimento, seria importante para a gerência mas daria pra controlar isso manualmente no início.
- Could: pagamento pelo aplicativo, seria bom para os clientes mas precisa de uma integração com um sistema de pagamento.
- Won't: chat com o veterinário e publicação de fotos dos animais. O chat exigiria mais tempo de desenvolvimento e os veterinários teriam que ficar disponíveis para responder. Já as fotos não ajudariam muito a resolver os problemas atuais da clínica.

Como só tem quatro meses para desenvolver o sistema, acho melhor focar primeiro nos agendamentos e no histórico dos animais.

### 4. Especificação de requisitos não funcionais

- Rápido: carregar a agenda e o histórico em até 3 segundos. Testaria com 20 usuários utilizando o sistema ao mesmo tempo.
- Seguro: cada usuário só pode acessar o que é permitido para ele. Tentaria acessar o histórico de outro animal usando a conta de um tutor sem permissão e verificaria se o sistema bloqueia.
- Fácil de usar: o tutor deve conseguir marcar uma consulta pelo celular em até 2 minutos. Pediria para alguns tutores testarem e marcaria o tempo que eles levam sem receber ajuda.

### 5. Validação dos requisitos

Uma forma seria reunir os envolvidos e revisar os requisitos com eles. Por exemplo, mostrar para o veterinário quais informações vão ter no histórico do animal e ver se está faltando algo que ele precisa.

Outra seria criar um protótipo do sistema e deixar que os usuários simulem algumas tarefas, como marcar uma consulta ou consultar um histórico. Assim daria pra corrigir algumas coisas antes de começar a desenvolver.

### 6. Desafio - Priorização da primeira versão

As cinco funcionalidades que eu escolheria seriam:

1. Agendamento de consultas: para os tutores conseguirem marcar pelo celular sem precisar ligar para a clínica ou mandar mensagem.
2. Controle da agenda: ajuda a recepção a organizar os horários e evitar que duas consultas sejam marcadas no mesmo horário.
3. Consulta do histórico: facilita o trabalho dos veterinários, que não vão precisar ficar procurando informações em várias fichas.
4. Atualização do histórico: o veterinário precisa registrar as informações das novas consultas, senão o histórico vai acabar ficando desatualizado.
5. Lembretes de vacinação: ajuda os tutores a não esquecerem as datas das vacinas dos animais.

O login e o controle de acesso fariam parte da segurança do sistema.

Deixando as outras funções para depois, a gerência ainda teria que fazer os relatórios manualmente e os pagamentos e a comunicação continuariam sendo feitos da forma que já são hoje. Sobre a parte das fotos, não vejo muito problema em deixar para uma versão futura.
