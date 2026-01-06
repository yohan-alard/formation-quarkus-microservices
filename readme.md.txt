ce repository contient les éléments de la formation
https://www.udemy.com/course/quarkus-building-microservices-with-quarkus

# usefull command

## bootstraping projet
mvn -U io.quarkus:quarkus-maven-plugin:create -DprojectGroupId=org.agoncal.quarkus.microservices -DprojectArtifactId=rest-book -DclassName="org.agoncal.quarkus.microservices.book.BookResource" -Dpath="/api/books" -Dextensions="resteasy-jsonb, smallrye-openapi"
mvn -U io.quarkus:quarkus-maven-plugin:create -DprojectGroupId=org.agoncal.quarkus.microservices -DprojectArtifactId=rest-number -DclassName="org.agoncal.quarkus.microservices.number.NumberResource" -Dpath="/api/numbers"  -Dextensions="resteasy-jsonb, smallrye-openapi"

## native compilation
mvn package "-Dquarkus.package.type=native" "-Dquarkus.native.container-build=true" -Dmaven.test.skip=true
utilise une image docker pour faire une compilation linux

## ajouter une extension
mvn quarkus:add-extension -Dextensions="quarkus-smallrye-fault-tolerance"




