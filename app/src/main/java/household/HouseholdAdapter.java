package household;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.example.rbim.R;
import com.example.rbim.database.Household;

public class HouseholdAdapter extends RecyclerView.Adapter<HouseholdAdapter.HouseholdViewHolder> {

    private List<Household> householdList = new ArrayList<>();

    public HouseholdAdapter() {
        // Empty constructor
    }

    @NonNull
    @Override
    public HouseholdViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_household, parent, false);
        return new HouseholdViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HouseholdViewHolder holder, int position) {
        Household household = householdList.get(position);
        holder.textHead.setText(household.getHeadName());
        holder.textPurok.setText(household.getPurok());
        holder.textBarangay.setText(household.getBarangay());
        holder.textMunicipality.setText(household.getMunicipality());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), HouseholdDetailActivity.class);
            intent.putExtra("household_id", household.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return householdList.size();
    }

    public void updateData(List<Household> newList) {
        householdList = newList;
        notifyDataSetChanged();
    }

    static class HouseholdViewHolder extends RecyclerView.ViewHolder {

        TextView textHead, textPurok, textBarangay, textMunicipality;

        public HouseholdViewHolder(@NonNull View itemView) {
            super(itemView);
            textHead = itemView.findViewById(R.id.textHouseholdHead);
            textPurok = itemView.findViewById(R.id.textPurok);
            textBarangay = itemView.findViewById(R.id.textBarangay);
            textMunicipality = itemView.findViewById(R.id.textMunicipality);
        }
    }
}