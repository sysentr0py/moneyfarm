package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.SelectionOption;
import com.moneyfarm.ui.TagView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemSelectionOptionFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemSelectionOptionFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemSelectionOptionFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemSelectionOption;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "SelectionOption View");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final SelectionOption selectionOption = new SelectionOption(context, null, 0, 6, null);
        selectionOption.setupComponent("Sustainable investing", SelectionOption.CheckboxState.CHECKED, "More ESG than ever", new SelectionOption.Badge("ESG", TagView.Style.Esg.INSTANCE), Integer.valueOf(R.drawable.flag_it), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSelectionOptionFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemSelectionOptionFragment.setup$lambda$3$lambda$2$lambda$0(SelectionOption.this, view);
            }
        }, new SelectionOption.Action("Learn more", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemSelectionOptionFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemSelectionOptionFragment.setup$lambda$3$lambda$2$lambda$1(SelectionOption.this, view);
            }
        }));
        Unit unit = Unit.INSTANCE;
        addContent(parent, selectionOption);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$3$lambda$2$lambda$0(SelectionOption selectionOption, View view) {
        Toast.makeText(selectionOption.getContext(), "Card tapped", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$3$lambda$2$lambda$1(SelectionOption selectionOption, View view) {
        Toast.makeText(selectionOption.getContext(), "Learn more", 0).show();
    }
}
