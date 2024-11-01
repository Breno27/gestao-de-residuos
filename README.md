# Gestão de Resíduos

Para rodar o programa com o Gateway e Service-Discovery, você deverá adicionar os seguintes repositórios separados nos diretórios dessa maneira:

### Gateway
```link
https://github.com/Breno27/gateway
```

service-discovery
```link
    https://github.com/Breno27/service-discovery
```

docker-compose e collection do insomnia
````link
    https://drive.google.com/drive/folders/1aFtuxO_IzmxLtuQM3OjzgzCXwUgVTHvb?usp=drive_link
````

Estrutura dos Diretórios
    
```
gestao-de-residuos-ms
    ├── gestao-de-residuos
    ├── gateway
    ├── service-discovery
    └── docker-compose
 ```

Comando para Subir os Containers

```cmd
    docker-compose up --build
```

o banco de dados deve ser configurado para acesso total à funcionalidade, não deixei disponibilizado pois foi criado baseado num db fechado oracle da faculdade 

para validação de que está tudo de pé, acesse o link

```link
    http://localhost:5050
```

e poderá visualizar o gateway e o gestaoderesiduos assim que estiver de pé

Você poderá visualizar o Gateway e o Gestão de Resíduos assim que estiverem de pé. Obs: Às vezes, demora um pouco para reconhecer que está de pé e o cliente retorna 404 Not Found. Apenas aguarde até ficar totalmente funcional.

para rodar os testes basta rodar no terminal

```cmd
    mvn test
```