package com.kce.asessment.service;

import com.kce.asessment.model.Weather;
import com.kce.asessment.repository.WeatherRepository;
import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.List;

@Service
public class CsvLoaderService {

    @Autowired
    private WeatherRepository weatherRepository;

    public void loadCsv() {
        try {
            InputStream inputStream = getClass().getResourceAsStream("/testset.csv");

            if (inputStream == null) {
                throw new RuntimeException("CSV file not found!");
            }

            CSVReader reader = new CSVReader(new InputStreamReader(inputStream));
            List<String[]> rows = reader.readAll();

            for (int i = 1; i < rows.size(); i++) { // skip header
                String[] row = rows.get(i);

                Weather weather = new Weather();
                weather.setDate(LocalDate.parse(row[0]));
                weather.setTemperature(Double.parseDouble(row[1]));
                weather.setHumidity(Double.parseDouble(row[2]));
                weather.setPressure(Double.parseDouble(row[3]));
                weather.setCondition(row[4]);

                weatherRepository.save(weather);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}