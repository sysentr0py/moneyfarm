package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailAdvantagesBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailAdvantagesViewHolder.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailAdvantagesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailAdvantagesBinding;", "onShowStories", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailAdvantagesBinding;Lkotlin/jvm/functions/Function0;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailAdvantagesBinding;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailAdvantagesViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceBranchDetailAdvantagesBinding binding;
    private final Function0<Unit> onShowStories;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceBranchDetailAdvantagesViewHolder(EntryLifeInsuranceBranchDetailAdvantagesBinding binding, Function0<Unit> onShowStories) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onShowStories, "onShowStories");
        this.binding = binding;
        this.onShowStories = onShowStories;
        CellSelectionDetailedCardSlice root = binding.getRoot();
        CellSelectionDetailedCardSlice.setupSlice$default(root, true, true, false, 4, null);
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = root;
        CellSelectionDetailed.setHeader$default(cellSelectionDetailedCardSlice, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16204getProductDetailLifeInsuranceBranchesAdvantagesTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
        root.showChevron();
        CellSelectionDetailed.setIcon$default(cellSelectionDetailedCardSlice, R.drawable.ic_product_intro_sicura_advantages, null, 2, null);
        root.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailAdvantagesViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LifeInsuranceBranchDetailAdvantagesViewHolder.this.onShowStories.invoke();
            }
        });
    }

    public final EntryLifeInsuranceBranchDetailAdvantagesBinding getBinding() {
        return this.binding;
    }
}
