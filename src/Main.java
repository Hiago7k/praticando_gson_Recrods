import com.google.gson.Gson;

class Main{
    static void main() {
        {

        String jsonPessoa = "{\"nome\":\"Rodrigo\",\"idade\":20,\"cidade\":\"Brasília\"}";
            Gson  gson = new Gson();
            PessoaRCD pessoaRCD = gson.fromJson(jsonPessoa, PessoaRCD.class);

            System.out.println("Objeto Pessoa: "+ pessoaRCD);
        }
    }
}
