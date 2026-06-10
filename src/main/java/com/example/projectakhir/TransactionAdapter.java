package com.example.projectakhir;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;


public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {



public interface OnDeleteClickListener {
    void onDeleteClick(int position);
}
    public interface OnItemClickListener {
        void onItemClick(int position);
    }
    private OnItemClickListener itemClickListener;
    public TransactionAdapter(List<Transaction> transactionList, OnDeleteClickListener deleteClickListener, OnItemClickListener itemClickListener) {
        this.transactionList = transactionList;
        this.deleteClickListener = deleteClickListener;
        this.itemClickListener = itemClickListener;
    }

    private List<Transaction> transactionList;
private OnDeleteClickListener deleteClickListener;
    public TransactionAdapter(List<Transaction> transactionList, OnDeleteClickListener deleteListener) {
        this.transactionList = transactionList;
        this.deleteClickListener = deleteListener;
    }


public static class TransactionViewHolder extends RecyclerView.ViewHolder{
    TextView tvDescription, tvCategory, tvDate, tvAmount;

    public TransactionViewHolder(View itemView){
        super(itemView);
        tvDescription = itemView.findViewById(R.id.tvTransactionDescription);
        tvCategory = itemView.findViewById(R.id.tvTransactionCategory);
        tvDate = itemView.findViewById(R.id.tvTransactionDate);
        tvAmount = itemView.findViewById(R.id.tvTransactionAmount);
    }
}



@Override
public TransactionViewHolder onCreateViewHolder (ViewGroup parent,int viewType) {
    View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_transaction, parent, false);
    return new TransactionViewHolder(view);
}

@Override
public void onBindViewHolder(TransactionViewHolder holder, int position){
    Transaction transaction = transactionList.get(position);
    holder.tvDescription.setText(transaction.getDescription());
    holder.tvCategory.setText(transaction.getCategory());
    holder.tvDate.setText(transaction.getDate());
    String amount = (transaction.isIncome() ? "+ $" : "- $")
            +String.format("%.2f",transaction.getAmount());
    holder.tvAmount.setText(amount);

    holder.itemView.findViewById(R.id.btnDelete).setOnClickListener(vi -> {
        if (deleteClickListener != null) {
            deleteClickListener.onDeleteClick(position);
        }
        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) {
                itemClickListener.onItemClick(position);
            }
        });
    });
}

@Override
public int getItemCount() {
    return transactionList.size();
}

public void updateList(List<Transaction> newList) {
    this.transactionList = newList;
    notifyDataSetChanged();
  }

}