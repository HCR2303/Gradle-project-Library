package com.paquete;

import com.paquete.BusinessModule;
import com.paquete.domain.Author;
import com.paquete.domain.Book;
import com.paquete.domain.User;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.Optional;



public class Application{
    public static void main(String[] args) throws IOException {
        BusinessModule businessModule=new BusinessModule();
        BusinessModule.bienvenida();
        boolean ingress=businessModule.userRegistered();
        boolean continueProcess=true;
        try{
            while (continueProcess){
                Optional<User> currentUser=Optional.empty();
                if (ingress){
                    currentUser=Optional.of(businessModule.ingress());
                }else {
                    currentUser=Optional.of(BusinessModule.createNewUser());
                }
                if (currentUser.isPresent()){

                  Optional<String> selection=businessModule.printOptions(
                        "Búsqueda de libro",
                        "Búsqueda por autor",
                        "Devolver libro",
                        "Eliminar usuario",
                        "Salir");


                  switch (selection.get()){

                      case "1"->{
                          Optional<Object> selection2=Optional.empty();
                            selection2=businessModule.searchSelection("book");
                            if (selection2.isPresent()) {
                                boolean response =businessModule.questionYN("¿Deseas agregarlo a tu lista de préstamos?");
                                if (response) {
                                    businessModule.solicitudeBook(currentUser.get(), (Book) selection2.get());
                                }
                            }
                            continueProcess=false;

                      }
                      case "2"->{
                          Optional<Object> selection2=Optional.empty();
                          selection2=businessModule.searchSelection("author");
                          if (selection2.isPresent()) {
                              boolean response =businessModule.questionYN("¿Deseas agregarlo a tu lista de préstamos?");
                              if (response) {
                                  businessModule.solicitudeBook(currentUser.get(), (Book) selection2.get());
                              }
                          }
                          continueProcess=false;
                      }
                      case "3"->{
                          businessModule.returnBook(currentUser.get());
                          continueProcess=false;
                      }
                      case "4"->{
                          businessModule.deleteAccount(currentUser.get());
                          continueProcess=false;
                      }
                      case "5"->{continueProcess=false;}
                  }

                }
            }
            businessModule.farewell();

        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }

    }

}
