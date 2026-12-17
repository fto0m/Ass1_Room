package com.example.roomactivity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> userList;

    public UserAdapter(List<User> userList) {
        this.userList = userList;
    }

    public void setUsers(List<User> users) {
        this.userList = users;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.tvName.setText(user.name);
        holder.tvUsername.setText("@" + user.username);
        holder.tvEmail.setText(user.email);
        holder.tvPhone.setText("Phone: " + user.phone);
        holder.tvWebsite.setText("Web: " + user.website);

        if (user.address != null) {
            holder.tvAddress.setText(user.address.toString());
            if (user.address.geo != null) {
                holder.tvGeo.setText("Geo: Lat " + user.address.geo.lat + ", Lng " + user.address.geo.lng);
            }
        }

        if (user.company != null) {
            String companyInfo = user.company.name + "\n" + user.company.catchPhrase + "\n" + user.company.bs;
            holder.tvCompany.setText(companyInfo);
        }
    }

    @Override
    public int getItemCount() {
        return userList != null ? userList.size() : 0;
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvUsername, tvEmail, tvPhone, tvWebsite, tvAddress, tvGeo, tvCompany;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvUsername = itemView.findViewById(R.id.tv_username);
            tvEmail = itemView.findViewById(R.id.tv_email);
            tvPhone = itemView.findViewById(R.id.tv_phone);
            tvWebsite = itemView.findViewById(R.id.tv_website);
            tvAddress = itemView.findViewById(R.id.tv_address);
            tvGeo = itemView.findViewById(R.id.tv_geo);
            tvCompany = itemView.findViewById(R.id.tv_company);
        }
    }
}
