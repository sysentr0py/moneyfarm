package com.moneyfarm.sections.instrument.corporateactions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionDetailsActivity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsActivity;", "Lcom/moneyfarm/MfAbsActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "restoreSavedInstanceState", "getRestoreSavedInstanceState", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionDetailsActivity extends MfAbsActivity {
    public static final String CORPORATE_ACTION_ID = "corporateActionId";
    public static final String INSTRUMENT_ID_KEY = "instrumentId";
    public static final String PORTFOLIO_ID_KEY = "portfolioId";
    private final boolean edgeToEdgeContent = true;
    private final boolean restoreSavedInstanceState = true;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1110442059, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$3$lambda$2;
                onCreate$lambda$3$lambda$2 = CorporateActionDetailsActivity.onCreate$lambda$3$lambda$2(CorporateActionDetailsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$3$lambda$2;
            }
        }));
        ((FrameLayout) findViewById(R.id.mainContent)).addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2(final CorporateActionDetailsActivity corporateActionDetailsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2587L143,61@2572L158:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1110442059, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity.onCreate.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:61)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1958015687, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$3$lambda$2$lambda$1;
                    onCreate$lambda$3$lambda$2$lambda$1 = CorporateActionDetailsActivity.onCreate$lambda$3$lambda$2$lambda$1(CorporateActionDetailsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$3$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2$lambda$1(final CorporateActionDetailsActivity corporateActionDetailsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2625L87,62@2609L103:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1958015687, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:62)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1548253607, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$3$lambda$2$lambda$1$lambda$0;
                    onCreate$lambda$3$lambda$2$lambda$1$lambda$0 = CorporateActionDetailsActivity.onCreate$lambda$3$lambda$2$lambda$1$lambda$0(CorporateActionDetailsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$3$lambda$2$lambda$1$lambda$0;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2$lambda$1$lambda$0(CorporateActionDetailsActivity corporateActionDetailsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2651L39:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1548253607, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:63)");
            }
            CorporateActionDetailsActivityKt.CorporateActionDetailsScreen(corporateActionDetailsActivity.getAppRouter(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* compiled from: CorporateActionDetailsActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsActivity$Companion;", "", "<init>", "()V", "PORTFOLIO_ID_KEY", "", "INSTRUMENT_ID_KEY", "CORPORATE_ACTION_ID", "launch", "", "context", "Landroid/content/Context;", "instrumentId", CorporateActionDetailsActivity.CORPORATE_ACTION_ID, "portfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String instrumentId, String corporateActionId, String portfolioId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            context.startActivity(new Intent(context, (Class<?>) CorporateActionDetailsActivity.class).putExtra("instrumentId", instrumentId).putExtra(CorporateActionDetailsActivity.CORPORATE_ACTION_ID, corporateActionId).putExtra("portfolioId", portfolioId));
        }
    }
}
