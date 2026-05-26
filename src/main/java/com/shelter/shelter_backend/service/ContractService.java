package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.entity.AdoptionApplication;
import com.shelter.shelter_backend.entity.Animal;
import com.shelter.shelter_backend.entity.Client;
import com.shelter.shelter_backend.repository.AdoptionApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class ContractService {
    private final AdoptionApplicationRepository applicationRepository;

    public byte[] generateContract(Long applicationId) {
        AdoptionApplication app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        Client client = app.getClient();
        Animal animal = app.getAnimal();
        if (animal == null) throw new RuntimeException("Animal not linked to application");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        //PdfWriter writer = new PdfWriter(baos);
        //PdfDocument pdf = new PdfDocument(writer);
        //Document document = new Document(pdf);

        // Шрифт
        //PdfFont font = PdfFontFactory.createFont(FontConstants.HELVETICA);
        //document.setFont(font);

        //document.add(new Paragraph("ДОГОВОР О ПЕРЕДАЧЕ ЖИВОТНОГО").setBold().setFontSize(18).setTextAlignment(TextAlignment.CENTER));
        //document.add(new Paragraph(" "));
        //document.add(new Paragraph("г. Москва                                     " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))));
        //document.add(new Paragraph(" "));
        //document.add(new Paragraph("Приют для животных «Добрые руки» (далее – Приют) в лице представителя ________________________________________, действующего на основании Устава, и " + client.getFullName() + " (далее – Новый владелец) заключили настоящий договор о нижеследующем:"));
        //document.add(new Paragraph(" "));
        //document.add(new Paragraph("1. Приют передаёт, а Новый владелец принимает животное:"));
        //document.add(new Paragraph("   - Вид: " + animal.getSpecies()));
        //document.add(new Paragraph("   - Кличка: " + animal.getName()));
        //document.add(new Paragraph("   - Порода: " + (animal.getBreed() != null ? animal.getBreed() : "не указана")));
        //document.add(new Paragraph("   - Возраст: " + animal.getAge() + " лет"));
        //document.add(new Paragraph("   - Пол: " + animal.getGender()));
        //document.add(new Paragraph(" "));
        //document.add(new Paragraph("2. Новый владелец обязуется обеспечить животному надлежащий уход, своевременное ветеринарное обслуживание и гуманное обращение."));
        //document.add(new Paragraph("3. Приют вправе проводить проверки условий содержания животного в течение 6 месяцев после передачи."));
        //document.add(new Paragraph("4. В случае невозможности дальнейшего содержания животного Новый владелец обязуется вернуть его в Приют или найти нового ответственного владельца, уведомив Приют."));
        //document.add(new Paragraph("5. Настоящий договор вступает в силу с момента подписания."));
        //document.add(new Paragraph(" "));
        //document.add(new Paragraph("Подписи сторон:"));
        //document.add(new Paragraph(" "));
        //document.add(new Paragraph("Приют: ____________________"));
        //document.add(new Paragraph("Новый владелец: " + client.getFullName() + " ____________________"));

        //document.close();
        return baos.toByteArray();
    }
}