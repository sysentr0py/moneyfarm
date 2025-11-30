package com.moneyfarm.sections.newproductintro.detail;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailFeesTableBinding;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.newproductintro.detail.composables.FeesTableKt;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailFeesTableViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailFeesTableViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailFeesTableBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailFeesTableBinding;)V", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$FeesTable;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailFeesTableViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryProductIntroDetailFeesTableBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailFeesTableViewHolder(EntryProductIntroDetailFeesTableBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(final ProductIntro.FeesTable data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.header.getRoot().setText(data.getHeader());
        this.binding.content.setContent(ComposableLambdaKt.composableLambdaInstance(2112856719, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFeesTableViewHolder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit bind$lambda$1;
                bind$lambda$1 = ProductIntroDetailFeesTableViewHolder.bind$lambda$1(ProductIntro.FeesTable.this, (Composer) obj, ((Integer) obj2).intValue());
                return bind$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1(final ProductIntro.FeesTable feesTable, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C13@674L62,13@659L77:ProductIntroDetailFeesTableViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2112856719, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFeesTableViewHolder.bind.<anonymous> (ProductIntroDetailFeesTableViewHolder.kt:13)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-408617581, true, new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFeesTableViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$1$lambda$0;
                    bind$lambda$1$lambda$0 = ProductIntroDetailFeesTableViewHolder.bind$lambda$1$lambda$0(ProductIntro.FeesTable.this, (Composer) obj, ((Integer) obj2).intValue());
                    return bind$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1$lambda$0(ProductIntro.FeesTable feesTable, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@692L30:ProductIntroDetailFeesTableViewHolder.kt#w3z8ub");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-408617581, i, -1, "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailFeesTableViewHolder.bind.<anonymous>.<anonymous> (ProductIntroDetailFeesTableViewHolder.kt:14)");
            }
            FeesTableKt.FeesTable(null, feesTable.getEntries(), composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
