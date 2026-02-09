/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Articulo;
import Modelo.CadenaBusqueda;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author jordi
 */
public class GestorBusqueda {
    
    public ArrayList<Articulo> articulos = new ArrayList<>();
    public ArrayList<CadenaBusqueda> cadenas = new ArrayList<>();
    
    public void cargarCadena(){
        cadenas.add(new CadenaBusqueda(
                "Troubleshooting AND Support OR Service OR Incident Management",
                3235
        ));
        
        cadenas.add(new CadenaBusqueda(
                "help AND desk OR ITIL OR Customer AND Service",
                17507
        ));
        
        cadenas.add(new CadenaBusqueda(
                "(service desk OR help desk) AND (automation OR AI) AND ticketing NOT outsourcing",
                653
        ));
    }

    public void cargarArticulos() {

        articulos.add(new Articulo(
            "AutoTSG: Learning and Synthesis for Incident Troubleshooting",
            "Shetty M., Bansal C., Upadhyayula S., Radhakrishna A., Gupta A.",
            "2022",
            "ACM",
            "ESEC/FSE",
            "Proposes AutoTSG, a framework that automates troubleshooting guides using machine learning and program synthesis to improve incident management in cloud services.",
            "Incident management, Troubleshooting, Machine learning",
             1
        ));

        articulos.add(new Articulo(
            "Improving Network Management with Software Defined Networking",
            "Kim H., Feamster N.",
            "2013",
            "IEEE",
            "IEEE Communications Magazine",
            "Explains how Software Defined Networking improves network management by separating control and data planes and enabling high-level network policies.",
            "SDN, Network management, Troubleshooting",
             1
        ));

        articulos.add(new Articulo(
            "Pingmesh: A Large-Scale System for Data Center Network Latency Measurement and Analysis",
            "Guo C., Yuan L., Xiang D., Dang Y., Huang R.",
            "2015",
            "ACM",
            "Computer Communication Review",
            "Introduces Pingmesh, a system for measuring latency in large data centers to support troubleshooting and SLA monitoring.",
            "Data centers, Network latency, Troubleshooting",
             1
        ));

        articulos.add(new Articulo(
            "JavaScript Library for Incorporating Remote Help Desk into Web Applications",
            "Kikuchi K., Kamada M., Noguchi H., Ohtaki Y., Niibori M.",
            "2026",
            "Springer",
            "Lecture Notes on Data Engineering",
            "Presents a JavaScript library that enables remote help desk functionality inside web applications using Node.js.",
            "Help desk, JavaScript, Web applications",
             2
        ));

        articulos.add(new Articulo(
            "Enhancing Large Language Models with Retrieval Augmented Generation for a Trusted Help Desk Solution",
            "Tabib M., Abdeljaoued-Tej I., Raouafi H.",
            "2026",
            "Springer",
            "Lecture Notes in Networks and Systems",
            "Describes a Retrieval Augmented Generation model for IT help desks to improve technical support accuracy and user trust.",
            "LLM, Help desk, Retrieval augmented generation",
             2
        ));

        articulos.add(new Articulo(
            "Optimization of Help Desk Processes: A Focus from ITIL",
            "Paredes Chicaiza M., Pailiacho Mena V., Robayo Jácome D.",
            "2018",
            "Elsevier",
            "Espacios",
            "Analyzes ITIL-based strategies to optimize help desk processes and improve customer satisfaction.",
            "ITIL, Help desk, Incident management",
             2
        ));

        articulos.add(new Articulo(
            "A Machine Learning Based Help Desk System for IT Service Management",
            "Al-Hawari F., Barham H.",
            "2019",
            "Elsevier",
            "Journal of King Saud University",
            "Presents a machine learning help desk system that classifies tickets automatically to reduce resolution time.",
            "Machine learning, Help desk, ITSM",
             3
        ));

        articulos.add(new Articulo(
            "A Hybrid Knowledge-Based Machine Learning Approach for Ticket Classification in the AWS Cloud",
            "Nowak-Brzezinska A., Drabek D.",
            "2025",
            "Elsevier",
            "Procedia Computer Science",
            "Proposes a hybrid ML and rule-based approach for support ticket classification deployed on AWS.",
            "Ticket classification, AWS, Hybrid AI",
             3
        ));

        articulos.add(new Articulo(
            "Human vs Automated Data Annotation for ML-Driven Support Ticket Classification",
            "Fuchs S., Schnellbach J., Wittges H., Krcmar H.",
            "2025",
            "Elsevier",
            "Data & Knowledge Engineering",
            "Compares human and automated data annotation approaches for training machine learning support ticket classifiers.",
            "Data annotation, Machine learning, Help desk",
             3
        ));
    }

     public List<Articulo> getArticulosPorCadena(int cadenaId) {
        return articulos.stream()
                .filter(art -> art.getCadenaBusqueda() == cadenaId)
                .collect(Collectors.toList());
    }
}
    

