package com.example.clinic;

import com.example.clinic.model.Address;
import com.example.clinic.model.Consultation;
import com.example.clinic.model.Patient;
import com.example.clinic.service.ConsultationService;
import com.example.clinic.service.PatientService;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class TerminalUI {
    private final PatientService patientService;
    private final ConsultationService consultationService;
    private final Scanner sc = new Scanner(System.in);
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public TerminalUI(PatientService patientService, ConsultationService consultationService) {
        this.patientService = patientService;
        this.consultationService = consultationService;
    }

    public void start() {
        while (true) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1) CRUD Pacientes");
            System.out.println("2) CRUD Endereços");
            System.out.println("3) CRUD Consultas");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": patientMenu(); break;
                case "2": addressMenu(); break;
                case "3": consultationMenu(); break;
                case "0": System.out.println("Saindo..."); return;
                default: System.out.println("Opção inválida"); break;
            }
        }
    }

    private void patientMenu() {
        while (true) {
            System.out.println("\n--- CRUD PACIENTES ---");
            System.out.println("1) Criar paciente");
            System.out.println("2) Editar paciente");
            System.out.println("3) Listar pacientes");
            System.out.println("4) Deletar paciente");
            System.out.println("0) Voltar");
            System.out.print("Escolha: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": createPatient(); break;
                case "2": editPatient(); break;
                case "3": listPatients(); break;
                case "4": deletePatient(); break;
                case "0": return;
                default: System.out.println("Opção inválida"); break;
            }
        }
    }

    private void createPatient() {
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("CPF: "); String cpf = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Telefone: "); String phone = sc.nextLine();
        Patient p = new Patient(null, nome, cpf, email, phone);
        patientService.create(p);
        System.out.println("Paciente criado: " + p);
    }

    private void editPatient() {
        System.out.print("ID do paciente: "); Long id = Long.parseLong(sc.nextLine());
        Optional<Patient> op = patientService.findById(id);
        if (!op.isPresent()) { System.out.println("Paciente não encontrado"); return; }
        Patient p = op.get();
        System.out.print("Nome ("+p.getName()+"): "); String nome = sc.nextLine();
        if (!nome.isEmpty()) p.setName(nome);
        System.out.print("CPF ("+p.getCpf()+"): "); String cpf = sc.nextLine();
        if (!cpf.isEmpty()) p.setCpf(cpf);
        System.out.print("Email ("+p.getEmail()+"): "); String email = sc.nextLine();
        if (!email.isEmpty()) p.setEmail(email);
        System.out.print("Telefone ("+p.getPhone()+"): "); String ph = sc.nextLine();
        if (!ph.isEmpty()) p.setPhone(ph);
        patientService.update(p);
        System.out.println("Atualizado: " + p);
    }

    private void listPatients() {
        List<Patient> all = patientService.findAll();
        if (all.isEmpty()) { System.out.println("Nenhum paciente cadastrado"); return; }
        all.forEach(System.out::println);
    }

    private void deletePatient() {
        System.out.print("ID do paciente para deletar: "); Long id = Long.parseLong(sc.nextLine());
        patientService.delete(id);
        System.out.println("Paciente deletado (se existia)"); 
    }

    private void addressMenu() {
        while (true) {
            System.out.println("\n--- CRUD ENDEREÇOS ---");
            System.out.println("1) Adicionar endereço a paciente");
            System.out.println("2) Remover endereço de paciente");
            System.out.println("3) Listar endereços de paciente");
            System.out.println("0) Voltar");
            System.out.print("Escolha: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": addAddress(); break;
                case "2": removeAddress(); break;
                case "3": listPatientAddresses(); break;
                case "0": return;
                default: System.out.println("Opção inválida"); break;
            }
        }
    }

    private void addAddress() {
        System.out.print("ID do paciente: "); Long pid = Long.parseLong(sc.nextLine());
        System.out.print("Estado: "); String state = sc.nextLine();
        System.out.print("Cidade: "); String city = sc.nextLine();
        System.out.print("Rua: "); String street = sc.nextLine();
        System.out.print("Número: "); String number = sc.nextLine();
        System.out.print("CEP: "); String cep = sc.nextLine();
        Address a = new Address(null, state, city, street, number, cep);
        try {
            Address saved = patientService.addAddress(pid, a);
            System.out.println("Endereço adicionado: " + saved);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void removeAddress() {
        System.out.print("ID do paciente: "); Long pid = Long.parseLong(sc.nextLine());
        System.out.print("ID do endereço: "); Long aid = Long.parseLong(sc.nextLine());
        try {
            patientService.removeAddressFromPatient(pid, aid);
            System.out.println("Endereço removido e deletado do repositório");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void listPatientAddresses() {
        System.out.print("ID do paciente: "); Long pid = Long.parseLong(sc.nextLine());
        Optional<Patient> p = patientService.findById(pid);
        if (!p.isPresent()) { System.out.println("Paciente não encontrado"); return; }
        List<Address> addrs = p.get().getAddresses();
        if (addrs.isEmpty()) { System.out.println("Paciente não tem endereços"); return; }
        addrs.forEach(System.out::println);
    }

    private void consultationMenu() {
        while (true) {
            System.out.println("\n--- CRUD CONSULTAS ---");
            System.out.println("1) Agendar consulta");
            System.out.println("2) Editar/Reschedule consulta");
            System.out.println("3) Listar consultas");
            System.out.println("4) Deletar consulta");
            System.out.println("5) Alterar status (confirmar/cancelar)");
            System.out.println("0) Voltar");
            System.out.print("Escolha: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1": createConsultation(); break;
                case "2": editConsultation(); break;
                case "3": listConsultations(); break;
                case "4": deleteConsultation(); break;
                case "5": changeConsultationStatus(); break;
                case "0": return;
                default: System.out.println("Opção inválida"); break;
            }
        }
    }

    private void createConsultation() {
        try {
            System.out.print("ID do paciente: "); Long pid = Long.parseLong(sc.nextLine());
            System.out.print("Data e hora (yyyy-MM-dd HH:mm): "); String ds = sc.nextLine();
            LocalDateTime dt = LocalDateTime.parse(ds, fmt);
            Consultation c = new Consultation(null, dt, pid);
            consultationService.create(c);
            System.out.println("Consulta criada: " + c);
        } catch (Exception e) {
            System.out.println("Erro ao criar consulta: " + e.getMessage());
        }
    }

    private void editConsultation() {
        try {
            System.out.print("ID da consulta: "); Long id = Long.parseLong(sc.nextLine());
            Optional<Consultation> op = consultationService.findById(id);
            if (!op.isPresent()) { System.out.println("Consulta não encontrada"); return; }
            Consultation c = op.get();
            System.out.print("Nova data e hora (yyyy-MM-dd HH:mm) - vazio para manter (atual="+c.getDatetime().format(fmt)+"): "); String ds = sc.nextLine();
            if (!ds.isEmpty()) c.setDatetime(LocalDateTime.parse(ds, fmt));
            consultationService.update(c);
            System.out.println("Atualizada: " + c);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listConsultations() {
        List<Consultation> all = consultationService.findAll();
        if (all.isEmpty()) { System.out.println("Nenhuma consulta"); return; }
        all.forEach(System.out::println);
    }

    private void deleteConsultation() {
        System.out.print("ID da consulta: "); Long id = Long.parseLong(sc.nextLine());
        consultationService.delete(id);
        System.out.println("Consulta deletada (se existia)"); 
    }

    private void changeConsultationStatus() {
        System.out.print("ID da consulta: "); Long id = Long.parseLong(sc.nextLine());
        Optional<Consultation> op = consultationService.findById(id);
        if (!op.isPresent()) { System.out.println("Consulta não encontrada"); return; }
        Consultation c = op.get();
        System.out.println("Status atual: " + c.getStatus());
        System.out.println("1) Confirmar");
        System.out.println("2) Cancelar");
        System.out.println("3) Reagendar (alterar data/hora)");
        System.out.print("Escolha: "); String opt = sc.nextLine().trim();
        switch (opt) {
            case "1": c.setStatus(Consultation.Status.CONFIRMED); consultationService.update(c); System.out.println("Confirmada"); break;
            case "2": c.setStatus(Consultation.Status.CANCELLED); consultationService.update(c); System.out.println("Cancelada"); break;
            case "3": System.out.print("Nova data/hora (yyyy-MM-dd HH:mm): "); String ds = sc.nextLine(); c.setDatetime(LocalDateTime.parse(ds, fmt)); consultationService.update(c); System.out.println("Reagendada"); break;
            default: System.out.println("Opção inválida"); break;
        }
    }
}
