package com.moneyfarm.sections.thematics.fragments.recap;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryThematicsRecapAssetBreakdownBinding;
import com.moneyfarm.databinding.EntryThematicsRecapComponentsBreakdownBinding;
import com.moneyfarm.databinding.EntryThematicsRecapPerformanceBinding;
import com.moneyfarm.databinding.EntryThematicsRecapSuitabilityErrorBinding;
import com.moneyfarm.sections.thematics.fragments.recap.models.AbsThematicsRecapViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapAssetBreakdownViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapComponentsBreakdownViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapHeaderViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapPerformanceViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSuitabilityErrorViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSupportViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.AbsThematicsRecapViewHolder;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.ThematicsRecapAssetBreakdownViewHolder;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.ThematicsRecapComponentsBreakdownViewHolder;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.ThematicsRecapHeaderViewHolder;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.ThematicsRecapPerformanceViewHolder;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.ThematicsRecapSuitabilityErrorViewHolder;
import com.moneyfarm.sections.thematics.fragments.recap.viewholder.ThematicsRecapSupportViewHolder;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.InfoSmallCard;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "thematicsRecapDelegate", "Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapDelegate;", "<init>", "(Lcom/moneyfarm/sections/thematics/fragments/recap/ThematicsRecapDelegate;)V", "viewHolderList", "", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "pushViewHolderModel", "", "viewHolderModel", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapAdapter extends RecyclerView.Adapter<AbsThematicsRecapViewHolder> {
    public static final int $stable = 8;
    private final ThematicsRecapDelegate thematicsRecapDelegate;
    private final List<AbsThematicsRecapViewHolderModel> viewHolderList;

    public ThematicsRecapAdapter(ThematicsRecapDelegate thematicsRecapDelegate) {
        Intrinsics.checkNotNullParameter(thematicsRecapDelegate, "thematicsRecapDelegate");
        this.thematicsRecapDelegate = thematicsRecapDelegate;
        this.viewHolderList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pushViewHolderModel$lambda$0(AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel, AbsThematicsRecapViewHolderModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getViewHolderId(), absThematicsRecapViewHolderModel.getViewHolderId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pushViewHolderModel$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final synchronized void pushViewHolderModel(final AbsThematicsRecapViewHolderModel viewHolderModel) {
        Intrinsics.checkNotNullParameter(viewHolderModel, "viewHolderModel");
        List<AbsThematicsRecapViewHolderModel> list = this.viewHolderList;
        final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean pushViewHolderModel$lambda$0;
                pushViewHolderModel$lambda$0 = ThematicsRecapAdapter.pushViewHolderModel$lambda$0(AbsThematicsRecapViewHolderModel.this, (AbsThematicsRecapViewHolderModel) obj);
                return Boolean.valueOf(pushViewHolderModel$lambda$0);
            }
        };
        list.removeIf(new Predicate() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapAdapter$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean pushViewHolderModel$lambda$1;
                pushViewHolderModel$lambda$1 = ThematicsRecapAdapter.pushViewHolderModel$lambda$1(Function1.this, obj);
                return pushViewHolderModel$lambda$1;
            }
        });
        this.viewHolderList.add(viewHolderModel);
        List<AbsThematicsRecapViewHolderModel> list2 = this.viewHolderList;
        if (list2.size() > 1) {
            CollectionsKt.sortWith(list2, new Comparator() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapAdapter$pushViewHolderModel$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((AbsThematicsRecapViewHolderModel) t).getItemWeight()), Integer.valueOf(((AbsThematicsRecapViewHolderModel) t2).getItemWeight()));
                }
            });
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.viewHolderList.get(position).getViewHolderType().getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AbsThematicsRecapViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == ThematicsViewHolderType.Header.INSTANCE.getViewType()) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ThematicsRecapHeaderViewHolder(new HeaderSimple(context, null, 0, 6, null), parent);
        }
        if (viewType == ThematicsViewHolderType.AssetBreakdown.INSTANCE.getViewType()) {
            EntryThematicsRecapAssetBreakdownBinding inflate = EntryThematicsRecapAssetBreakdownBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ThematicsRecapAssetBreakdownViewHolder(inflate, parent);
        }
        if (viewType == ThematicsViewHolderType.Performance.INSTANCE.getViewType()) {
            EntryThematicsRecapPerformanceBinding inflate2 = EntryThematicsRecapPerformanceBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new ThematicsRecapPerformanceViewHolder(inflate2, parent);
        }
        if (viewType == ThematicsViewHolderType.ComponentsBreakdown.INSTANCE.getViewType()) {
            EntryThematicsRecapComponentsBreakdownBinding inflate3 = EntryThematicsRecapComponentsBreakdownBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new ThematicsRecapComponentsBreakdownViewHolder(inflate3, parent);
        }
        if (viewType == ThematicsViewHolderType.Other.INSTANCE.getViewType()) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new ThematicsRecapSupportViewHolder(new InfoSmallCard(context2, null, 0, 6, null), parent);
        }
        if (viewType == ThematicsViewHolderType.SuitabilityError.INSTANCE.getViewType()) {
            EntryThematicsRecapSuitabilityErrorBinding inflate4 = EntryThematicsRecapSuitabilityErrorBinding.inflate(LayoutInflater.from(parent.getContext()));
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new ThematicsRecapSuitabilityErrorViewHolder(inflate4, parent);
        }
        throw new IllegalStateException("Unsupported ViewHolder " + viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AbsThematicsRecapViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ThematicsRecapHeaderViewHolder) {
            AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel = this.viewHolderList.get(position);
            Intrinsics.checkNotNull(absThematicsRecapViewHolderModel, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapHeaderViewHolderModel");
            ((ThematicsRecapHeaderViewHolder) holder).setItem((ThematicsRecapHeaderViewHolderModel) absThematicsRecapViewHolderModel);
            return;
        }
        if (holder instanceof ThematicsRecapAssetBreakdownViewHolder) {
            AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel2 = this.viewHolderList.get(position);
            Intrinsics.checkNotNull(absThematicsRecapViewHolderModel2, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapAssetBreakdownViewHolderModel");
            ((ThematicsRecapAssetBreakdownViewHolder) holder).setItem((ThematicsRecapAssetBreakdownViewHolderModel) absThematicsRecapViewHolderModel2, this.thematicsRecapDelegate);
            return;
        }
        if (holder instanceof ThematicsRecapPerformanceViewHolder) {
            AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel3 = this.viewHolderList.get(position);
            Intrinsics.checkNotNull(absThematicsRecapViewHolderModel3, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapPerformanceViewHolderModel");
            ((ThematicsRecapPerformanceViewHolder) holder).setItem((ThematicsRecapPerformanceViewHolderModel) absThematicsRecapViewHolderModel3, this.thematicsRecapDelegate);
            return;
        }
        if (holder instanceof ThematicsRecapSupportViewHolder) {
            AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel4 = this.viewHolderList.get(position);
            Intrinsics.checkNotNull(absThematicsRecapViewHolderModel4, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSupportViewHolderModel");
            ((ThematicsRecapSupportViewHolder) holder).setItem((ThematicsRecapSupportViewHolderModel) absThematicsRecapViewHolderModel4, this.thematicsRecapDelegate);
        } else if (holder instanceof ThematicsRecapSuitabilityErrorViewHolder) {
            AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel5 = this.viewHolderList.get(position);
            Intrinsics.checkNotNull(absThematicsRecapViewHolderModel5, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSuitabilityErrorViewHolderModel");
            ((ThematicsRecapSuitabilityErrorViewHolder) holder).setItem((ThematicsRecapSuitabilityErrorViewHolderModel) absThematicsRecapViewHolderModel5);
        } else if (holder instanceof ThematicsRecapComponentsBreakdownViewHolder) {
            AbsThematicsRecapViewHolderModel absThematicsRecapViewHolderModel6 = this.viewHolderList.get(position);
            Intrinsics.checkNotNull(absThematicsRecapViewHolderModel6, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapComponentsBreakdownViewHolderModel");
            ((ThematicsRecapComponentsBreakdownViewHolder) holder).setItem((ThematicsRecapComponentsBreakdownViewHolderModel) absThematicsRecapViewHolderModel6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.viewHolderList.size();
    }
}
