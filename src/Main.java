import com.google.gson.Gson;

class Main{
    static void main() {
        {
        Gson  gson = new Gson();
        Pessoa pessoa = new Pessoa();
        String json = "teste";

        PessoaRCD pessoaRCD = gson.fromJson(json, PessoaRCD.class);
        
        }
    }
}
