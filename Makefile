JAVAC = javac
SRC_DIR = src
CLASSES_DIR = classes
JUNIT = junit-console.jar

SRC_FILES = \
	src/gameUtil/biome/*.java \
	src/gameUtil/building/*.java \
	src/gameUtil/cost/*.java \
	src/gameUtil/item/*.java \
	src/gameUtil/player/*.java \
	src/gameUtil/listchooser/*.java \
	src/action/*.java \
	src/map/*.java \
	src/util/*.java

TEST_FILES = \
	test/gameUtil/biome/*.java \
	test/gameUtil/building/*.java \
	test/gameUtil/cost/*.java \
	test/gameUtil/item/*.java \
	test/map/*.java \
	test/util/*.java \
	test/action/*.java \

#CLASS_FILES = $(patsubst $(SRC_DIR)/%.java, $(CLASSES_DIR)/%.class, $(SRC_FILES))

all : Livrable3Ares Livrable3Demeter

Livrable3Demeter: $(SRC_FILES)
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/action/Livrable3Demeter.java -d $(CLASSES_DIR)

Livrable3Ares: $(SRC_FILES)
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/action/Livrable3Ares.java -d $(CLASSES_DIR)
	

clean:
	rm -rf $(CLASSES_DIR)

jar:
	make clean
	make Livrable3Ares
	make Livrable3Demeter
	jar cvfe livrable3Ares.jar action.Livrable3Ares -C $(CLASSES_DIR) .
	jar cvfe Livrable3Demeter.jar action.Livrable3Demeter -C $(CLASSES_DIR) .

doc:
	javadoc -quiet -sourcepath $(SRC_FILES) -subpackages gameUtil.cost gameUtil.biome gameUtil.building gameUtil.item gameUtil.player gameUtil.listchooser map util action -d docs


tryAres:
	java -classpath $(CLASSES_DIR) action.Livrable3Ares 15 15

tryDemeter:
	java -classpath $(CLASSES_DIR) action.Livrable3Demeter 15 15

test: $(TEST_FILES)
	make clean
	make
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/gameUtil/item/*.java -d $(CLASSES_DIR)
	javac -classpath $(JUNIT):$(CLASSES_DIR) $(TEST_FILES)
	java -jar $(JUNIT) -classpath test:classes -scan-classpath
