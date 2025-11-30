package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.databinding.EntryLifeInsuranceBranchDetailLineSelectorBinding;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import com.moneyfarm.ui.MfChipGroup;
import com.moneyfarm.ui.mappers.ComponentsMapperKt;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceBranchDetailLineSelectorViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/lifeinsurance/LifeInsuranceBranchDetailLineSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailLineSelectorBinding;", "onMultiBranchLineChanged", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "", "<init>", "(Lcom/moneyfarm/databinding/EntryLifeInsuranceBranchDetailLineSelectorBinding;Lkotlin/jvm/functions/Function1;)V", "bind", "data", "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranchDetail$Section$MultiBranchLineSelector;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceBranchDetailLineSelectorViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryLifeInsuranceBranchDetailLineSelectorBinding binding;
    private final Function1<LifeInsuranceLine.MultiBranch, Unit> onMultiBranchLineChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LifeInsuranceBranchDetailLineSelectorViewHolder(EntryLifeInsuranceBranchDetailLineSelectorBinding binding, Function1<? super LifeInsuranceLine.MultiBranch, Unit> onMultiBranchLineChanged) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onMultiBranchLineChanged, "onMultiBranchLineChanged");
        this.binding = binding;
        this.onMultiBranchLineChanged = onMultiBranchLineChanged;
        MfChipGroup root = binding.getRoot();
        List<LifeInsuranceLine.MultiBranch> entries = DomainmodelExtensionsKt.getEntries(LifeInsuranceLine.MultiBranch.INSTANCE);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        int i = 0;
        for (Object obj : entries) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new MfChipGroup.Item(i, isNotAttached.m4toTextrcJrKQc(ComponentsMapperKt.getLabelKey((LifeInsuranceLine.MultiBranch) obj), new MfSParam[0]), null, false, 12, null));
            i = i2;
        }
        MfChipGroup.setItems$default(root, arrayList, false, 2, null);
        this.binding.getRoot().setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceBranchDetailLineSelectorViewHolder$$ExternalSyntheticLambda0
            @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
            public final void onCheckedChanged(ChipGroup chipGroup, List list) {
                LifeInsuranceBranchDetailLineSelectorViewHolder._init_$lambda$2(LifeInsuranceBranchDetailLineSelectorViewHolder.this, chipGroup, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(LifeInsuranceBranchDetailLineSelectorViewHolder lifeInsuranceBranchDetailLineSelectorViewHolder, ChipGroup chipGroup, List selected) {
        Intrinsics.checkNotNullParameter(chipGroup, "<unused var>");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Integer num = (Integer) CollectionsKt.firstOrNull(selected);
        if (num != null) {
            lifeInsuranceBranchDetailLineSelectorViewHolder.onMultiBranchLineChanged.invoke(DomainmodelExtensionsKt.getEntries(LifeInsuranceLine.MultiBranch.INSTANCE).get(num.intValue()));
        }
    }

    public final void bind(LifeInsuranceBranchDetail.Section.MultiBranchLineSelector data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.getRoot().setSelectedIds(CollectionsKt.listOf(Integer.valueOf(data.getSelectedIndex())));
    }
}
