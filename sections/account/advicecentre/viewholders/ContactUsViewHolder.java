package com.moneyfarm.sections.account.advicecentre.viewholders;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryAdviceCentreContactUsBinding;
import com.moneyfarm.sections.account.advicecentre.models.ContactUsRow;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContactUsViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/viewholders/ContactUsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryAdviceCentreContactUsBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryAdviceCentreContactUsBinding;)V", "bind", "", "row", "Lcom/moneyfarm/sections/account/advicecentre/models/ContactUsRow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ContactUsViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryAdviceCentreContactUsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUsViewHolder(EntryAdviceCentreContactUsBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(ContactUsRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        InfoSmallCard infoSmallCard = this.binding.contactUsCard;
        infoSmallCard.setTitle(row.getTitle());
        infoSmallCard.setText(row.getDescription());
        String ctaLabel = row.getCtaLabel();
        final Function1<View, Unit> ctaCallback = row.getCtaCallback();
        infoSmallCard.setButtonCTA(ctaLabel, new View.OnClickListener() { // from class: com.moneyfarm.sections.account.advicecentre.viewholders.ContactUsViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        });
    }
}
