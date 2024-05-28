# gestao-de-residuos

## para usuárops

Como não tivemos aula de docker-compose confeso que deixei um pouco a desejar
então não consegui fazer ele bater no link de verificação de saude do sistema para assim subir o outro
como solução e gartantia de que o projeto suba corretamente, adicionei um script com dalay de 60s entre os containers pra garantia de efuncionamento
start_with_delay.sh
então pode demorar por volta de 3 min para subida completa do projeto, mas ta lindo!


no arquivo do insomnia deixei bem detalhadinho as pastas, mas tem uma bem interessante que quero que dê atenção

Em Recipiente de lixo -> Atualiza Rcipiente ou Cadastra Reecipiente

quando atualizado o nivel para 70% da capacidade, ou já cadastrado assim, atualizada a tabela de notificação.
onde pode validar nos scripts sql direto no banco do RM98136
e também nos http's da pasta de notificação.


## para colaboradores do projeto

NÃO REALIZAR ALTERAÇÕES DIRETO NA MAIN 

para contribuir ao projeto, crie uma branch localmente para abertura de um PR

utilize o comando:

*git checkout -b \<nome da sua branch\>*

realize as alterações que realiza subir dentro da sua branch

ao final pode utilizar:

git push

e assim o próprio git te recomendará o comando correto para subida das alterações

git push --set-upstream origin <nome da sua branch>
(pode ser resumido em *git push -u origin \<nome da sua branch\>*)

ao abrir o github dentro do projeto terá a opção de compare & pull request para criação do PR

onde terá de ser revisado e aprovado para realização do merge.