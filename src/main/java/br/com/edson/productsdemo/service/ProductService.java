package br.com.edson.productsdemo.service;

import br.com.edson.productsdemo.dto.ProductRequest;
import br.com.edson.productsdemo.exception.ResourceNotFoundException;
import br.com.edson.productsdemo.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public ProductService() {
        seedProducts();
    }

    public List<Product> findAll(String search, String category) {
        return products.stream()
                .filter(product -> matchesSearch(product, search))
                .filter(product -> matchesCategory(product, category))
                .sorted(Comparator.comparing(Product::getId))
                .collect(Collectors.toList());
    }

    public Product findById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com id: " + id));
    }

    public Product create(ProductRequest request) {
        Product product = new Product(
                sequence.incrementAndGet(),
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock(),
                request.getCategory()
        );
        products.add(product);
        return product;
    }

    public Product update(Long id, ProductRequest request) {
        Product product = findById(id);
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setCategory(request.getCategory());
        return product;
    }

    public void delete(Long id) {
        Product product = findById(id);
        products.remove(product);
    }

    public long count() {
        return products.size();
    }

    private boolean matchesSearch(Product product, String search) {
        if (search == null || search.isBlank()) {
            return true;
        }
        String normalized = search.toLowerCase(Locale.ROOT);
        return product.getName().toLowerCase(Locale.ROOT).contains(normalized)
                || product.getDescription().toLowerCase(Locale.ROOT).contains(normalized)
                || product.getCategory().toLowerCase(Locale.ROOT).contains(normalized);
    }

    private boolean matchesCategory(Product product, String category) {
        if (category == null || category.isBlank()) {
            return true;
        }
        return product.getCategory().equalsIgnoreCase(category);
    }

    private void seedProducts() {
        addSeed("Notebook Pro 14", "Notebook para desenvolvimento e produtividade", "Eletrônicos", "6499.90", 12);
        addSeed("Mouse Sem Fio", "Mouse ergonômico com conexão USB", "Acessórios", "119.90", 80);
        addSeed("Teclado Mecânico", "Teclado com switches táteis e iluminação", "Acessórios", "349.90", 35);
        addSeed("Monitor 27", "Monitor Full HD para trabalho e jogos", "Eletrônicos", "899.90", 20);
        addSeed("Headset Gamer", "Headset com microfone e som estéreo", "Acessórios", "229.90", 42);
        addSeed("Cadeira Office", "Cadeira ergonômica para escritório", "Móveis", "799.90", 10);
        addSeed("Mesa Gamer", "Mesa resistente para setup completo", "Móveis", "599.90", 8);
        addSeed("Webcam Full HD", "Webcam para chamadas e gravações", "Eletrônicos", "199.90", 25);
        addSeed("Microfone USB", "Microfone de mesa para podcasts", "Eletrônicos", "299.90", 18);
        addSeed("SSD 1TB", "SSD NVMe para alta performance", "Hardware", "489.90", 30);
        addSeed("Memória RAM 16GB", "Memória DDR4 para desktop", "Hardware", "279.90", 22);
        addSeed("Placa de Vídeo", "GPU dedicada para edição e jogos", "Hardware", "2499.90", 6);
        addSeed("Fonte 650W", "Fonte certificada para computador", "Hardware", "389.90", 16);
        addSeed("Gabinete Mid Tower", "Gabinete com boa ventilação", "Hardware", "329.90", 14);
        addSeed("Roteador Wi-Fi", "Roteador dual-band para casa", "Rede", "259.90", 21);
        addSeed("Switch 8 Portas", "Switch gigabit para rede local", "Rede", "189.90", 19);
        addSeed("Cabo HDMI", "Cabo HDMI 2 metros", "Cabos", "39.90", 100);
        addSeed("Cabo de Rede", "Cabo RJ45 Cat6 3 metros", "Cabos", "24.90", 120);
        addSeed("Carregador USB-C", "Carregador rápido para dispositivos", "Acessórios", "89.90", 55);
        addSeed("Hub USB-C", "Hub com HDMI, USB e leitor de cartão", "Acessórios", "159.90", 33);
        addSeed("Impressora Wi-Fi", "Impressora multifuncional sem fio", "Eletrônicos", "699.90", 9);
        addSeed("Scanner Portátil", "Scanner compacto para documentos", "Eletrônicos", "449.90", 7);
        addSeed("Nobreak 1200VA", "Nobreak para proteção elétrica", "Energia", "649.90", 11);
        addSeed("Filtro de Linha", "Filtro com proteção contra surtos", "Energia", "59.90", 70);
        addSeed("Tablet 10", "Tablet para estudos e entretenimento", "Eletrônicos", "1299.90", 13);
        addSeed("Smartphone", "Smartphone Android com 128GB", "Eletrônicos", "1899.90", 17);
        addSeed("Suporte para Notebook", "Suporte ajustável em alumínio", "Acessórios", "99.90", 50);
        addSeed("Ring Light", "Iluminação para vídeos e lives", "Acessórios", "149.90", 27);
        addSeed("Controle Bluetooth", "Controle sem fio para jogos", "Games", "219.90", 24);
        addSeed("Console Portátil", "Console compacto para jogos", "Games", "999.90", 5);
    }

    private void addSeed(String name, String description, String category, String price, Integer stock) {
        products.add(new Product(
                sequence.incrementAndGet(),
                name,
                description,
                new BigDecimal(price),
                stock,
                category
        ));
    }
}
