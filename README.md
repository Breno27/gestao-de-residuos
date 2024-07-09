# gestao-de-residuos

para rodar o programa com o gateway e service-discovery terá que adicionar os seguintes repositórios separados nos diretórios dessa mmaneira à seguir

gateway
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

-----------------------------
gestao-de-residuos-ms
    -gestao-de-residuos
    -gateway
    -service-discovery
    docker-compose
-----------------------------

```cmd
    docker-compose up --build
```

o banco de dados deve ser configurado para acesso total à funcionalidade, não deixei disponibilizado pois foi criado baseado num db fechado oracle da faculdade 

para validação de que está tudo de pé, acesse o link

```link
    http://localhost:5050
```

e poderá visualizar o gateway e o gestaoderesiduos assim que estiver de pé

obs: as vezes demora um pouco pra reconhecer que está de pé e no client retorna 404 notfound,
só aguardar ficar totalmente funcional
