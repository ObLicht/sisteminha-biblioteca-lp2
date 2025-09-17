//está na main do outro repositório.

DVD dvd1 = new DVD("O Rei Leão", 1984, 89);
        minhaBiblioteca.cadastrarItem(dvd1);
        minhaBiblioteca.listarAcervo();

        minhaBiblioteca.realizarEmprestimo("125", "O Rei Leão");
        minhaBiblioteca.listarAcervo();

        double multa = dvd1.calcularMulta(5);
        System.out.println("Multa: R$" + multa);

        minhaBiblioteca.realizarDevolucao("O Rei Leão");
        minhaBiblioteca.listarAcervo();
