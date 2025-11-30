package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.StickyCTAs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemStickyCtas.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemStickyCtas;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "titlePaddingHorizontalRes", "", "getTitlePaddingHorizontalRes", "()I", "contentPaddingHorizontalRes", "getContentPaddingHorizontalRes", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemStickyCtas extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemStickyCTAs;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public int getTitlePaddingHorizontalRes() {
        return R.dimen.CommonMargin16;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public int getContentPaddingHorizontalRes() {
        return R.dimen.CommonMargin0;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Same line 50%");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final StickyCTAs stickyCTAs = new StickyCTAs(context, null, 0, 6, null);
        StickyCTAs.setupComponent$default(stickyCTAs, new StickyCTAs.StickyCtaModel("Create a portfolio", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$2$lambda$0(StickyCTAs.this, view);
            }
        }), new StickyCTAs.StickyCtaModel("Back", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$2$lambda$1(StickyCTAs.this, view);
            }
        }), null, 4, null);
        Unit unit = Unit.INSTANCE;
        addContent(parent, stickyCTAs);
        addTitle(parent, "Same line primary steals space");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final StickyCTAs stickyCTAs2 = new StickyCTAs(context2, null, 0, 6, null);
        StickyCTAs.setupComponent$default(stickyCTAs2, new StickyCTAs.StickyCtaModel("Create a wonderful portfolio with us", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$5$lambda$3(StickyCTAs.this, view);
            }
        }), new StickyCTAs.StickyCtaModel("Back", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$5$lambda$4(StickyCTAs.this, view);
            }
        }), null, 4, null);
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, stickyCTAs2);
        addTitle(parent, "No same line because primary is too large");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final StickyCTAs stickyCTAs3 = new StickyCTAs(context3, null, 0, 6, null);
        StickyCTAs.setupComponent$default(stickyCTAs3, new StickyCTAs.StickyCtaModel("Create a wonderful portfolio with Moneyfarm!", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$8$lambda$6(StickyCTAs.this, view);
            }
        }), new StickyCTAs.StickyCtaModel("Back", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$8$lambda$7(StickyCTAs.this, view);
            }
        }), null, 4, null);
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, stickyCTAs3);
        addTitle(parent, "No same line");
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        final StickyCTAs stickyCTAs4 = new StickyCTAs(context4, null, 0, 6, null);
        StickyCTAs.setupComponent$default(stickyCTAs4, new StickyCTAs.StickyCtaModel("Accept this recommendationnnn", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$11$lambda$9(StickyCTAs.this, view);
            }
        }), new StickyCTAs.StickyCtaModel("Edit your portfolio", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$11$lambda$10(StickyCTAs.this, view);
            }
        }), null, 4, null);
        Unit unit4 = Unit.INSTANCE;
        addContent(parent, stickyCTAs4);
        addTitle(parent, "Primary only");
        Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        final StickyCTAs stickyCTAs5 = new StickyCTAs(context5, null, 0, 6, null);
        StickyCTAs.setupComponent$default(stickyCTAs5, new StickyCTAs.StickyCtaModel("Primary CTA", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$13$lambda$12(StickyCTAs.this, view);
            }
        }), null, null, 4, null);
        Unit unit5 = Unit.INSTANCE;
        addContent(parent, stickyCTAs5);
        addTitle(parent, "Secondary only");
        Context context6 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        final StickyCTAs stickyCTAs6 = new StickyCTAs(context6, null, 0, 6, null);
        StickyCTAs.setupComponent$default(stickyCTAs6, null, new StickyCTAs.StickyCtaModel("Secondary CTA", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemStickyCtas$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemStickyCtas.setup$lambda$16$lambda$15$lambda$14(StickyCTAs.this, view);
            }
        }), null, 4, null);
        Unit unit6 = Unit.INSTANCE;
        addContent(parent, stickyCTAs6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$2$lambda$0(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Create", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$2$lambda$1(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Back to previous screen", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$5$lambda$3(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Create", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$5$lambda$4(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Back to previous screen", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$8$lambda$6(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Create", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$8$lambda$7(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Back", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$11$lambda$9(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Create", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$11$lambda$10(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Back to previous screen", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$13$lambda$12(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Primary CTA click", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$16$lambda$15$lambda$14(StickyCTAs stickyCTAs, View view) {
        Toast.makeText(stickyCTAs.getContext(), "Secondary CTA click", 0).show();
    }
}
