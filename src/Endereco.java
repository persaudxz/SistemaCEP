
    public class Endereco {

        String cep;
        String logradouro;
        String bairro;
        String localidade;
        String uf;

        @Override
        public String toString() {
            return "\nCEP: " + cep +
                    "\nLogradouro: " + logradouro +
                    "\nBairro: " + bairro +
                    "\nCidade: " + localidade +
                    "\nEstado: " + uf +
                    "\n----------------------";
        }
    }
