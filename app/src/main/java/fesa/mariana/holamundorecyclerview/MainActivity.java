package fesa.mariana.holamundorecyclerview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AdapterItem adapterItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        recyclerView = findViewById(R.id.recyclerView);


        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<ProductoModel> productos = obtenerProductos();

        adapterItem = new AdapterItem(this, productos);

        recyclerView.setAdapter(adapterItem);
    }


    public List<ProductoModel> obtenerProductos(){

        List<ProductoModel> productos = new ArrayList<>();

        productos.add(new ProductoModel(1,"Hawaiiana","Amada por muchos"));
        productos.add(new ProductoModel(2,"Mexicana","Porque un mexicano no puede faltar"));
        productos.add(new ProductoModel(3,"Pepperoni","La clásica favorita"));

        return productos;
    }
}