
clean:
	$ rm -rf classes Simulation.jar docs logs.txt

doc:
	@javadoc -d docs -sourcepath src/ -subpackages projet
	
cls: 
	$ javac -sourcepath src src/projet/ControlStations/*.java -d classes
	$ javac -sourcepath src src/projet/Exceptions/*.java -d classes
	$ javac -sourcepath src src/projet/Simulation/*.java -d classes
	$ javac -sourcepath src src/projet/Transports/*.java -d classes
	$ javac -sourcepath src src/projet/Transports/State/*.java -d classes
	$ javac -sourcepath src src/projet/Transports/Decorator/*.java -d classes
	$ javac -sourcepath src src/projet/Users/*.java -d classes

simulation:
	$ jar cvfe Simulation.jar projet.Simulation.Simulation -C classes projet

tests:
	$ javac -d classes -classpath junit-console.jar:classes test/ControlStations/*.java
	$ javac -d classes -classpath junit-console.jar:classes test/Users/*.java
	$ javac -d classes -classpath junit-console.jar:classes test/Transport/*.java

runtest:	
	$ java -jar junit-console.jar -classpath classes -scan-classpath
