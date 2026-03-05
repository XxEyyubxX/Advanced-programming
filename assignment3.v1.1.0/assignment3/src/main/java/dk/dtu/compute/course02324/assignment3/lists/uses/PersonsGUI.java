package dk.dtu.compute.course02324.assignment3.lists.uses;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import jakarta.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.Map;
import java.util.List;


/**
 * A GUI element that is allows the user to interact and
 * change a list of persons.
 *
 * @author Ekkart Kindler, ekki@dtu.dk
 */
public class PersonsGUI extends GridPane {

    /**
     * The list of persons to be maintained in this GUI.
     */
    final private List<Person> persons;

    private GridPane personsPane;

    // Creating four global labels, since they need to be updated
    private Label averageWeightLabel = new Label("Average weight: 0.0 kg");
    private Label mostNameLable = new Label("Most occurring name:");
    private Label MinAgeLable = new Label("The youngest person");
    private Label MaxAgeLable = new Label("The oldest person");

    // Text area for exceptions
    private TextArea textAreaExceptions;


    /**
     * Constructor which sets up the GUI attached a list of persons.
     *
     * @param persons the list of persons which is to be maintained in
     *                this GUI component; it must not be <code>null</code>
     */
    public PersonsGUI(@NotNull List<Person> persons) {
        this.persons = persons;

        this.setVgap(5.0);
        this.setHgap(5.0);



        // text filed for user entering a name
        TextField field = new TextField();
        field.setPrefColumnCount(5);
        field.setText("");

        // text filed for user entering a weight
        TextField weightField = new TextField();
        weightField.setPrefColumnCount(5);
        weightField.setText("");

        // text field for user entering age;
        TextField agefield = new TextField();
        agefield.setPrefColumnCount(5);
        agefield.setText("");

        // text filed for user entering an index
        TextField indexField = new TextField();
        indexField.setPrefColumnCount(5);
        indexField.setText("");

        // button for adding a new person to the list based on
        // the name and weight in the text field
        Button addButton = new Button("Add to the list");
        addButton.setOnAction(
                e -> { // useing double in case of user inputing a double value as their weight
                    try {
                        Person person = new Person(field.getText(), Double.parseDouble(weightField.getText()), Integer.parseInt(agefield.getText()));
                        persons.add(person);
                    } catch (NumberFormatException a) {
                        textAreaExceptions.appendText("A persons must be initialized with a (non null) value\n" +
                                "and a name and an weight greater than 0\n");
                    } catch (IllegalArgumentException a) {
                        textAreaExceptions.appendText(a.getMessage());
                    }
                    // makes sure that the GUI is updated accordingly
                    update();
                });


        // button for adding a new person to the list (based on
        // the name and index in the text field
        Button addAtIndexButton = new Button("Add at index");
        addAtIndexButton.setOnAction(
                e -> { // useing double in case of user inputing a double value as their weight
                    try {
                        Person person = new Person(field.getText(), Double.parseDouble(weightField.getText()), Integer.parseInt(agefield.getText()));
                        persons.add(Integer.parseInt(indexField.getText()), person);
                    } catch (NumberFormatException a) {
                        textAreaExceptions.appendText("Index is not a number\n");
                    } catch (IndexOutOfBoundsException a) {
                        textAreaExceptions.appendText("Index is out of bounds\n");
                    } catch (IllegalArgumentException a) {
                        textAreaExceptions.appendText(a.getMessage()); // message from person.java
                    }

                    // makes sure that the GUI is updated accordingly
                    update();
                });



        // button for clearing the list
        Button clearButton = new Button("Clear list");
        clearButton.setOnAction(
                e -> {
                    persons.clear();
                    // makes sure that the GUI is updated accordingly
                    update();
                });

        // Button timepass. This buttin, increases the age of a person with 1 year
        // If a person is older than 30, the persons weight will be increased wit 8%
        // Also if a person, is older than 99, it dies....

        Button timeButton=new Button("Pass-time");
        timeButton.setOnAction(
                e->{
                List<Person> tmp=persons.stream().map(p -> new Person(p.getName(), p.getAge() > 30 ? p.getWeight() * 1.08: p.getWeight(),
                                p.getAge() + 1))
                        .filter(p -> p.getAge() < 99)
                        .toList();
                //what we did here, is that we clear persons,
                //so that we can add our new informations
                    persons.clear();
                    persons.addAll(tmp);
                    update();
                }
        );

        // Button for clearing the exception text area
        Button clearExceptionButton = new Button("Clear exception box");
        clearExceptionButton.setOnAction(
                e -> {
                    textAreaExceptions.clear();
                    // makes sure that the GUI is updated accordingly
                    update();
                });




        Label nameLabel = new Label("Name:");
        Label weightLabel = new Label("Weight:");
        Label ageLabel = new Label("Age:");

        HBox personTextInfo = new HBox(nameLabel, weightLabel, ageLabel);
        personTextInfo.setSpacing(45.0);
        this.add(personTextInfo, 0, 0);

        HBox personInfo = new HBox(field, weightField, agefield);
        personInfo.setSpacing(5.0);
        this.add(personInfo, 0, 0);

        HBox addAdIndexBox = new HBox(addAtIndexButton, indexField);
        addAdIndexBox.setSpacing(5.0);
        this.add(addAdIndexBox, 0, 0);

        // combines the above elements into vertically arranged boxes
        // which are then added to the left column of the grid pane
        VBox actionBox = new VBox(personTextInfo, personInfo, addButton, addAdIndexBox,
                clearButton, clearExceptionButton, averageWeightLabel, mostNameLable, timeButton);
        actionBox.setSpacing(10.0);
        this.add(actionBox, 0, 0);


        // create the elements of the right column of the GUI
        // (scrollable person list) ...
        Label labelPersonsList = new Label("Persons:");

        personsPane = new GridPane();
        personsPane.setPadding(new Insets(5));
        personsPane.setHgap(5);
        personsPane.setVgap(5);

        ScrollPane scrollPane = new ScrollPane(personsPane);
        scrollPane.setMinWidth(300);
        scrollPane.setMaxWidth(300);
        scrollPane.setMinHeight(300);
        scrollPane.setMaxHeight(300);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        Label labelExceptions = new Label("Exceptions:");
        textAreaExceptions = new TextArea();
        textAreaExceptions.setWrapText(true);
        textAreaExceptions.setText("");
        textAreaExceptions.setEditable(false);
        textAreaExceptions.setScrollTop(Double.MAX_VALUE);

        ScrollPane exceptopnsSrollPane = new ScrollPane(textAreaExceptions);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);


        // ... and adds these elements to the right-hand columns of
        // the grid pane
        VBox personsList = new VBox(labelPersonsList, scrollPane, labelExceptions, exceptopnsSrollPane);
        personsList.setSpacing(5.0);
        this.add(personsList, 1, 0);

        // updates the values of the different components with the values from
        // the stack
        update();
    }

    /**
     * Updates the values of the GUI elements with the current values
     * from the list.
     */
    private void update() {
        personsPane.getChildren().clear();



        //this will start with checking if the list is empty first
        //if the list is empty, we will put "-" as a placeholder
        if(persons.isEmpty()){
            MinAgeLable.setText("-");
        }else{
        //now we are going to use a tenary, with the use
        //of stream(), and map, to go through
        //We also say, if there is no values in the list, we return a 0
        int minAge=persons.stream().map(p ->p.getAge())
                .reduce((before, after) -> before < after ? before : after)
                .get();

        //This will return the value, of the person with the highest weight
        //By first looking throug the list, and comparing
        //If no people in the list it will return 0
        int maxAge=persons.stream().map(p->p.getAge())
                .reduce((before, after) -> before < after ? after : before)
                .get();

            // text displayed for the maximum age
            MaxAgeLable.setText("Max age: " + maxAge);

            // text displayed for the minimum age
            MinAgeLable.setText("Min age: " + minAge);
        }


        // creating a hashmap
        Map<String, Integer> nameCounts = new HashMap<>();


        // adds all persons to the list in the personsPane (with
        // a delete button in front of it)
        // we also define averageweight
        double averageWeight = 0;
        double totalWeight = 0;

        for (int i=0; i < persons.size(); i++) {
            Person person = persons.get(i);

            // Here we make sure that the list is not empty
            // If the list is empty the system will crash
            if(persons.isEmpty()){
                averageWeight=0;
            }else{
            // calculates the total weight of all the persons in the list
            totalWeight=persons.stream().map(p->p.getWeight())
                    .reduce((before, after) -> before + after)
                    .get();


            }
            averageWeight=totalWeight / persons.size();
            //Here were gonna initialize and find the minimum weight
            //Using the lambda function

            // Adds the name to the hash map, if the name is new, it initializes the count to 1;
            // if it already exists, it increments the current count by 1.
            nameCounts.put(person.getName(), nameCounts.getOrDefault(person.getName(), 0) + 1);


            Label personLabel = new Label(i + ": " + person.toString());
            Button deleteButton = new Button("Delete");
            deleteButton.setOnAction(
                    e -> {
                        persons.remove(person);
                        update();
                    }
            );
            HBox entry = new HBox(deleteButton, personLabel);
            entry.setSpacing(5.0);
            entry.setAlignment(Pos.BASELINE_LEFT);
            personsPane.add(entry, 0, i);
        }

        if (!persons.isEmpty()) {
            averageWeight = totalWeight / persons.size();
        } else  {
            averageWeight = 0;
        }

        // text that is dispalyed
        averageWeightLabel.setText(String.format("Average weight: \n %.2f kg", averageWeight));


        // A placeholde for when the list is empty
        String mostFrequent = "-";
        int maxCount = 0; // keeps the count

        // Iterate through the hash map to identify the name with the highest occurrence count
        for (Map.Entry<String, Integer> entry : nameCounts.entrySet()) {
            // If the current name's count exceeds the highest count found so far, update it
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        // text that is displayed
        mostNameLable.setText("Most occurring name: \n" +
                 maxCount + " x " + mostFrequent);

    }
}

