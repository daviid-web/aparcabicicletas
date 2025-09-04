package aparcabicicletas.controller;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;

import aparcabicicletas.dao.AparcabicicletasDao;
import aparcabicicletas.model.Aparcabicicletas;
import aparcabicicletas.model.Barrio;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;

public class AparcabicicletasController implements Initializable{

    private static AparcabicicletasDao dao;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ListView<Aparcabicicletas> aparcabicicletaLista;

    @FXML
    private ComboBox<Barrio> barriosBox;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        dao = new AparcabicicletasDao();
        Set<Barrio> barrios = dao.getBarrios();
        barriosBox.getItems().addAll(barrios);
    }

    @FXML
    void seleccionaBarrio(ActionEvent event) {
        Barrio b = barriosBox.getSelectionModel().getSelectedItem();
        if (b != null) {
            Set<Aparcabicicletas> aparcabicis = b.getAparcabicicletas();
            aparcabicicletaLista.getItems().clear();
            aparcabicicletaLista.getItems().addAll(aparcabicis);
        }

    }
}