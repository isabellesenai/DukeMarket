/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

package br.dev.bella.dukemarket.javafx.controller;

import br.dev.bella.dukemarket.javafx.DAO.ProdutoDAO;
import br.dev.bella.dukemarket.javafx.model.Produto;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author Aluno
 */
public class ScrProdutosController implements Initializable {

    @FXML
    private TableView<Produto> tblProduto;

    @FXML
    private TableColumn<Produto, Integer> tcoId;

    @FXML
    private TableColumn<Produto, String> tcoCodBarras;

    @FXML
    private TableColumn<Produto, String> tcoDescricao;

    @FXML
    private TableColumn<Produto, Double> tcoQtd;

    @FXML
    private TableColumn<Produto, Double> tcoValorCompra;

    @FXML
    private TableColumn<Produto, Double> tcoValorVenda;

    @FXML
    private TableColumn<Produto, String> tcoDataCadastro;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtCodBarras;

    @FXML
    private TextField txtDescricao;

    @FXML
    private TextField txtQtd;

    @FXML
    private TextField txtValorCompra;

    @FXML
    private TextField txtValorVenda;

    @FXML
    private DatePicker dtpDataCadastro;

    private ProdutoDAO pDAO;
    private Produto pClicked;
    private boolean flagNovo = false;

    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        bindColumns();
        carregaDados();
    }

    private void bindColumns() {
        tcoId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tcoId.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoCodBarras.setCellValueFactory(new PropertyValueFactory<>("codBarras"));
        tcoCodBarras.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));

        tcoQtd.setCellValueFactory(new PropertyValueFactory<>("qtd"));
        tcoQtd.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoValorCompra.setCellValueFactory(new PropertyValueFactory<>("valorCompra"));
        tcoValorCompra.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoValorVenda.setCellValueFactory(new PropertyValueFactory<>("valorVenda"));
        tcoValorVenda.setStyle("-fx-alignment: CENTER_RIGHT;");

        tcoDataCadastro.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));
        tcoDataCadastro.setStyle("-fx-alignment: CENTER_RIGHT;");
    }

    public void carregaDados() {
        this.pDAO = new ProdutoDAO();
        this.tblProduto.getItems().setAll(pDAO.getResults());
    }

    @FXML
    private void btnNovoClick() {
        txtId.setText("auto");
        txtId.setEditable(false);
        txtCodBarras.setText("");
        txtCodBarras.requestFocus();
        txtDescricao.setText("");
        txtQtd.setText("");
        txtValorCompra.setText("");
        txtValorVenda.setText("");
        dtpDataCadastro.setValue(null);
        this.flagNovo = true;
    }

    @FXML
    public void tblProdutoOnMouseClicked() {
        this.pClicked = tblProduto.getSelectionModel().getSelectedItem();
        if (pClicked != null) {
            txtId.setText(String.valueOf(pClicked.getId()));
            txtId.setEditable(false);
            txtCodBarras.setText(pClicked.getCodBarras());
            txtDescricao.setText(pClicked.getDescricao());
            txtQtd.setText(String.valueOf(pClicked.getQtd()));
            txtValorCompra.setText(String.valueOf(pClicked.getValorCompra()));
            txtValorVenda.setText(String.valueOf(pClicked.getValorVenda()));
            this.flagNovo = false;

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            formatter = formatter.withLocale(Locale.US);
            LocalDate date = LocalDate.parse(pClicked.getDataCadastro(), formatter);
            dtpDataCadastro.setValue(date);
            dtpDataCadastro.setEditable(false);
        }
    }

    @FXML
    public void btnSalvarClick() {
        Produto p = new Produto();
        p.setCodBarras(txtCodBarras.getText());
        p.setDescricao(txtDescricao.getText());
        p.setQtd(Double.parseDouble(txtQtd.getText()));
        p.setValorCompra(Double.parseDouble(txtValorCompra.getText()));
        p.setValorVenda(Double.parseDouble(txtValorVenda.getText()));

        if (this.flagNovo) {
            this.pDAO.create(p);
        } else {
            p.setId(Integer.parseInt(txtId.getText()));
            this.pDAO.update(p);
        }
        this.carregaDados();
    }

    @FXML
    public void btnExcluirClick() {
        if (this.pClicked != null) {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirma Exclusão de Produto?");
            alert.setHeaderText(pClicked.getDescricao());
            alert.setContentText("Tem certeza que deseja excluir ?");
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                this.pDAO.delete(this.pClicked.getId());
                this.tblProduto.getItems().remove(this.pClicked);
                this.tblProduto.getSelectionModel().clearSelection();
                pClicked = null;
            }
        } else {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Ops!");
            alert.setHeaderText("Atenção");
            alert.setContentText("Você deve selecionar um registro antes de excluí-lo!");
            alert.showAndWait();
        }
    }
}