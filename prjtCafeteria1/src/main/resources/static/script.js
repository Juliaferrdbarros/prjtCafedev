document.addEventListener("DOMContentLoaded",()=>{

	const registroForm = document.getElementById("registroForm");

	const formPedido = document.getElementById("formPedido");

	

	registroForm.addEventListener("submit",cadastrarCliente);

	formPedido.addEventListener("submit", cadastrarPedido);

	

	}); 

		

	

	function cadastrarCliente(event){

		event.preventDefault();

		

		const nome = document.getElementById("name").value;

		const email = document.getElementById("email").value;



		const cliente = {

		       nome: nome,

		       email: email

		   };

		   

		   fetch("http://localhost:8080/clientes", {

		           method: "POST",

		           headers: { 

					"Content-Type": "application/json"

				 },

		           body: JSON.stringify(cliente)

		       })

			   

			   .then(response => response.json())

			   .then(data => {



			   	alert(`Cliente cadastrado! ID: ${data.id}`);



			   })	

			   

			    .catch(err => console.error(err));

	}

	

	

	

	function cadastrarPedido(event) {



	    event.preventDefault();



	    const descricao = document.getElementById("description").value;

	    const valorTotal = document.getElementById("price").value;

	    const dataPedido = document.getElementById("date").value;

	    const clienteId = document.getElementById("clienteId").value;



	    const pedido = {



	        descricao: descricao,

	        valorTotal: valorTotal,

	        dataPedido: dataPedido,

	        clienteId: clienteId

	    };



	    fetch("http://localhost:8080/pedidos", {



	        method: "POST",



	        headers: {

	            "Content-Type": "application/json"

	        },



	        body: JSON.stringify(pedido)

	    })





	    .then(() => {



	        alert("Pedido cadastrado com sucesso!");



	    })



	    .catch(error => {



	        alert("Erro ao cadastrar pedido");



	    });

	}

	

			

	

function listarPedidos() {

    fetch("http://localhost:8080/pedidos")

	.then(response => response.json())

	.then(data => {



    const lista = document.getElementById("listaPedidos");

	  lista.innerHTML = "";



	  data.forEach(pedido => {

	   lista.innerHTML += `   

	      <li>

	          ID: ${pedido.id} |

	          ${pedido.descricao} |

	          R$ ${pedido.valorTotal}

	      </li>

`;

 });

})



	.catch(error => console.error(error));

}









function buscarCliente() {

    const nome = document.getElementById("searchName").value;



    if (nome === "") {

        alert("Digite um nome");

        return;

    }



    fetch(`http://localhost:8080/clientes/buscar?nome=${nome}`)

        .then(response => {

            if (!response.ok) {

                throw new Error("Cliente não encontrado");

            }

            return response.json();

        })

		.then(data => {

		    const resultado = document.getElementById("resultadoPesquisa");



		      resultado.innerHTML = data.map(cliente => `

		   <p>ID: ${cliente.id} - ${cliente.nome} (${cliente.email})</p>

		            `).join("");

		        })



		  .catch(error => {

		    console.error(error);

		     document.getElementById("resultadoPesquisa").innerHTML = "Cliente não encontrado";

		        });



		





}



