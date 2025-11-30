package com.moneyfarm.sections.thematics.fragments;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.sections.thematics.models.EligibilityCriteria;
import com.moneyfarm.ui.IconValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioUnlockCriteriaAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/PortfolioUnlockCriteriaAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/sections/thematics/fragments/PortfolioUnlockCriteriaAdapter$CriteriaViewHolder;", "<init>", "()V", "criteria", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/models/EligibilityCriteria;", "Lkotlin/collections/ArrayList;", "updateCriteria", "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "CriteriaViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioUnlockCriteriaAdapter extends RecyclerView.Adapter<CriteriaViewHolder> {
    public static final int $stable = 8;
    private final ArrayList<EligibilityCriteria> criteria = new ArrayList<>();

    public final void updateCriteria(List<EligibilityCriteria> criteria) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        ArrayList<EligibilityCriteria> arrayList = this.criteria;
        arrayList.clear();
        arrayList.addAll(criteria);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CriteriaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new CriteriaViewHolder(new IconValue(context, null, 0, 6, null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CriteriaViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        EligibilityCriteria eligibilityCriteria = this.criteria.get(position);
        Intrinsics.checkNotNullExpressionValue(eligibilityCriteria, "get(...)");
        holder.bind(eligibilityCriteria);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.criteria.size();
    }

    /* compiled from: PortfolioUnlockCriteriaAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/PortfolioUnlockCriteriaAdapter$CriteriaViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "criteria", "Lcom/moneyfarm/sections/thematics/models/EligibilityCriteria;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class CriteriaViewHolder extends RecyclerView.ViewHolder {
        public static final int $stable = 8;
        private final View view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CriteriaViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
        }

        public final void bind(EligibilityCriteria criteria) {
            Drawable drawable$default;
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            int i = criteria.getRespected() ? R.color.TextLabelPositive : R.color.TextLabelNegative;
            View view = this.view;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.IconValue");
            IconValue iconValue = (IconValue) view;
            String text = criteria.getText();
            if (criteria.getRespected()) {
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("checkmark-circle-02");
                Context context = ((IconValue) this.view).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable$default = IconInterface.drawable$default(icon, context, 20, 0, i, 4, null);
            } else {
                HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("cancel-circle");
                Context context2 = ((IconValue) this.view).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawable$default = IconInterface.drawable$default(icon2, context2, 20, 0, i, 4, null);
            }
            iconValue.setupComponent(text, drawable$default);
        }
    }
}
