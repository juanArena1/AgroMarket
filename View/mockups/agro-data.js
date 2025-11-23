// Shared demo data and simple render helpers used by the mockup pages
const demoProducts = [
  {id:1, nombre:'Tomate orgánico', precio:1.75, stock:120, descripcion:'Tomates frescos de finca local.'},
  {id:2, nombre:'Cebolla morada', precio:0.95, stock:60, descripcion:'Cebolla de calidad.'},
  {id:3, nombre:'Lechuga romana', precio:1.20, stock:30, descripcion:'Crujiente y fresca.'},
  {id:4, nombre:'Mango', precio:2.50, stock:80, descripcion:'Mangos dulces por temporada.'},
  {id:5, nombre:'Papa criolla', precio:0.80, stock:200, descripcion:'Ideal para guisos.'},
  {id:6, nombre:'Zanahoria', precio:0.70, stock:140, descripcion:'Rica en vitaminas.'}
];

function renderProductsGrid(targetId='productosGrid'){
  const grid=document.getElementById(targetId); if(!grid) return;
  grid.innerHTML='';
  demoProducts.forEach(p=>{
    const card=document.createElement('div'); card.className='product-card';
    card.innerHTML=`<div class="p-img"><div class="p-placeholder">Img</div></div><div class="p-body"><div class="p-title">${p.nombre}</div><div class="p-sub">Stock: ${p.stock}</div><div class="p-foot"><div class="p-price">$${p.precio.toFixed(2)}</div><a class="btn small" href="detalle.html">Ver</a></div></div>`;
    grid.appendChild(card);
  });
}

function renderManageRows(){
  const tbody=document.getElementById('manageRows'); if(!tbody) return; tbody.innerHTML='';
  demoProducts.forEach(p=>{ const tr=document.createElement('tr'); tr.innerHTML=`<td>${p.nombre}</td><td>$${p.precio.toFixed(2)}</td><td>${p.stock}</td><td><button class='btn tiny'>Editar</button> <button class='btn tiny ghost'>Eliminar</button></td>`; tbody.appendChild(tr); });
}

// Auto-render on pages that include this script
document.addEventListener('DOMContentLoaded', ()=>{ renderProductsGrid(); renderManageRows(); });
