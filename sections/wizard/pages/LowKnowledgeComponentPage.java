package com.moneyfarm.sections.wizard.pages;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.ScreenFormPage;
import com.moneyfarm.ui.common.CellFormItemType;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LowKnowledgeComponentPage.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/pages/LowKnowledgeComponentPage;", "Lcom/moneyfarm/sections/wizard/pages/AbsPage;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setupComponent", "", MessageType.PAGE, "Lcom/moneyfarm/ui/ScreenFormPage;", "onShow", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class LowKnowledgeComponentPage extends AbsPage {
    public static final int $stable = 8;

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ScreenFormPage screenFormPage = new ScreenFormPage(context);
        setupComponent(screenFormPage);
        return screenFormPage;
    }

    private final void setupComponent(ScreenFormPage page) {
        Object obj;
        page.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14456getOnboardingLowKnowledgeTitleJxLJQgU(), new MfSParam[0]));
        page.setMarkdown(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14455getOnboardingLowKnowledgeTextJxLJQgU(), new MfSParam[0]));
        ViewGroup.LayoutParams layoutParams = page.getMHeader().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).weight = 1.0f;
        Iterator<T> it = getManager().getActions().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((WizardAction) ((Pair) obj).getFirst()).getType() == WizardAction.Type.Primary) {
                    break;
                }
            }
        }
        final Pair pair = (Pair) obj;
        if (pair != null) {
            CellFormItem addCell$default = ScreenFormPage.addCell$default(page, this, CellFormItemType.Empty, null, null, null, 0, null, 124, null);
            Context context = addCell$default.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
            addCell$default.setContent(buttonSimple);
            ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14454getOnboardingLowKnowledgeButtonJxLJQgU(), new MfSParam[0]), false, 2, null);
            buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
            ViewGroup.LayoutParams layoutParams2 = buttonSimple.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = buttonSimple.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
                marginLayoutParams.rightMargin = buttonSimple.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
                marginLayoutParams.topMargin = buttonSimple.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
                marginLayoutParams.bottomMargin = buttonSimple.getResources().getDimensionPixelSize(R.dimen.CommonMargin4);
                buttonSimple.setLayoutParams(marginLayoutParams);
            }
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.pages.LowKnowledgeComponentPage$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LowKnowledgeComponentPage.setupComponent$lambda$4$lambda$3$lambda$2(Pair.this, view);
                }
            });
            addCell$default.collapseTopIfEmpty(true);
            CellFormItem.collapseBottomIfEmpty$default(addCell$default, true, false, false, 6, null);
            addCell$default.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$4$lambda$3$lambda$2(Pair pair, View view) {
        ((Function1) pair.getSecond()).invoke(pair.getFirst());
    }

    @Override // com.moneyfarm.fragments.AbsPagerFragment
    public void onShow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onShow(view);
        ButtonSimple btnContinue = getParent().getBtnContinue();
        if (btnContinue != null) {
            btnContinue.setEnabled(true);
        }
    }
}
