public List<ItemDoAcervo> buscar(String termo) {
        List<ItemDoAcervo> resultados = new ArrayList<>();
        String termoLower = termo.toLowerCase();

        for (ItemDoAcervo item : acervo) {
            if (item.getTitulo().toLowerCase().contains(termoLower)) {
                resultados.add(item);
            }
            else if (item instanceof Livro) {
                Livro livro = (Livro) item;
                if (livro.getAutor().toLowerCase().contains(termoLower)) {
                    resultados.add(livro);
                }
            }
        }
        return resultados;
}