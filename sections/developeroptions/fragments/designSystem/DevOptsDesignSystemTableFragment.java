package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.Table;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemTableFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemTableFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemTableFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemTable;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$4$lambda$3$lambda$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$4$lambda$3$lambda$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$4$lambda$3$lambda$2(View view) {
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Table");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Table table = new Table(context, null, 0, 6, null);
        table.setup(CollectionsKt.listOf((Object[]) new Table.SectionModel[]{new Table.SectionModel(null, 0, CollectionsKt.listOf((Object[]) new Table.Entry[]{new Table.SectionModel.LabelValue("Entry 1 label", "10€", null, null, 12, null), new Table.SectionModel.LabelValue("Entry 2 label with info", "10€", null, new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTableFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemTableFragment.setup$lambda$4$lambda$3$lambda$0(view);
            }
        }, 4, null), new Table.SectionModel.LabelValue("Entry 3 label", "10€", "A long description example, this could go on two lines if needed", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTableFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemTableFragment.setup$lambda$4$lambda$3$lambda$1(view);
            }
        }), new Table.SectionModel.Link("Linkable text", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTableFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemTableFragment.setup$lambda$4$lambda$3$lambda$2(view);
            }
        })}), 2, null), new Table.SectionModel("Section 1", 0, CollectionsKt.listOf(new Table.SectionModel.LabelValue("Entry 1 label", "10€", null, null, 12, null)), 2, null), new Table.SectionModel("Section 2, with very very very very very very very very very very very very very long title", 0, CollectionsKt.listOf((Object[]) new Table.SectionModel.LabelValue[]{new Table.SectionModel.LabelValue("Entry 1 label", "30%", null, null, 12, null), new Table.SectionModel.LabelValue("Entry 2 label", "70%", null, null, 12, null), new Table.SectionModel.LabelValue("Entry 3 label", "Very very very long value", null, null, 12, null)}), 2, null), new Table.SectionModel("Section 3", 0, CollectionsKt.listOf(new Table.SectionModel.LabelValue("Entry 1, with very very very very very very very very very very very very very long label", "Value 1", null, null, 12, null)), 2, null), new Table.SectionModel("Section 4", 0, CollectionsKt.listOf(new Table.SectionModel.LabelValue("Entry 1, with very very very very very very very very very very very very very long label", "Very very very long value 1", null, null, 12, null)), 2, null)}));
        Unit unit = Unit.INSTANCE;
        addContent(parent, table);
    }
}
