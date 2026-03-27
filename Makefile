

#default make argument
default: build


#compiles the project into the bin
build:
	javac src/**/*.java -cp "lib/*:src" -d bin


#Runs the game
run:
	java -cp "bin:lib/jline-3.30.7.jar" app/Tetris


#clears previous javadoc, generates new javadoc
doc: 
	javadoc -cp "lib/jline-3.30.7.jar" src/**/*.java -d docs/javadoc

#clears the javadoc
clearD:
	rm -fr docs/javadoc

#clears the bin
clearB:
	rm -fr bin


clear: clearB clearD





