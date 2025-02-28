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
	src/map/*.java \
	src/util/*.java

TEST_FILES = \
	test/gameUtil/biome/*.java \
	test/gameUtil/building/*.java \
	test/gameUtil/cost/*.java \
	test/gameUtil/item/*.java \
	test/gameUtil/player/*.java \
	test/map/*.java \
	test/map/util/*.java \
	test/util/*.java

CLASS_FILES = $(patsubst $(SRC_DIR)/%.java, $(CLASSES_DIR)/%.class, $(SRC_FILES))

all: $(CLASS_FILES)

$(CLASSES_DIR)/%.class: $(SRC_DIR)/%.java
	@mkdir -p $(dir $@)
	$(JAVAC) -d $(CLASSES_DIR) $<

clean:
	rm -rf $(CLASSES_DIR)

jar:
	clean
	make
	jar cvfe livrable2.jar gameUtil.building.Livrable2 -C classes .

doc:
	javadoc -quiet -sourcepath src -subpackages gameUtil.cost gameUtil.biome gameUtil.building gameUtil.item gameUtil.player map util -d docs


it:
	rm -rf $(CLASSES_DIR)
	javac -sourcepath src src/gameUtil/building/Livrable2.java -d classes
	java -classpath classes gameUtil.building.Livrable2 15 15

test : 
	rm -rf $(CLASSES_DIR)
	make
	javac -classpath $(JUNIT):$(CLASSES_DIR) $(TEST_FILES)
	java -jar $(JUNIT) -classpath test:classes -scan-classpath
