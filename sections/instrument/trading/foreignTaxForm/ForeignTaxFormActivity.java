package com.moneyfarm.sections.instrument.trading.foreignTaxForm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.KeyEnum;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ForeignTaxFormActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity;", "Lcom/moneyfarm/MfAbsActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "ForeignTaxSource", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ForeignTaxFormActivity extends MfAbsActivity {
    public static final String PARAM_SOURCE = "SOURCE";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ForeignTaxFormActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "Lcom/moneyfarm/i18n/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "INVALID", "FROM_REQUIRED_ACTION", "FROM_INSTRUMENT_PAGE", "FROM_GS_INSTRUMENT_PAGE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ForeignTaxSource implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ForeignTaxSource[] $VALUES;
        private final String key;
        public static final ForeignTaxSource INVALID = new ForeignTaxSource("INVALID", 0, "invalid");
        public static final ForeignTaxSource FROM_REQUIRED_ACTION = new ForeignTaxSource("FROM_REQUIRED_ACTION", 1, "from_required_action");
        public static final ForeignTaxSource FROM_INSTRUMENT_PAGE = new ForeignTaxSource("FROM_INSTRUMENT_PAGE", 2, "from_instrument_page");
        public static final ForeignTaxSource FROM_GS_INSTRUMENT_PAGE = new ForeignTaxSource("FROM_GS_INSTRUMENT_PAGE", 3, "from_gs_instrument_page");

        private static final /* synthetic */ ForeignTaxSource[] $values() {
            return new ForeignTaxSource[]{INVALID, FROM_REQUIRED_ACTION, FROM_INSTRUMENT_PAGE, FROM_GS_INSTRUMENT_PAGE};
        }

        public static EnumEntries<ForeignTaxSource> getEntries() {
            return $ENTRIES;
        }

        public static ForeignTaxSource valueOf(String str) {
            return (ForeignTaxSource) Enum.valueOf(ForeignTaxSource.class, str);
        }

        public static ForeignTaxSource[] values() {
            return (ForeignTaxSource[]) $VALUES.clone();
        }

        private ForeignTaxSource(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.i18n.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            ForeignTaxSource[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: ForeignTaxFormActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$Companion;", "", "<init>", "()V", "PARAM_SOURCE", "", "launch", "", "context", "Landroid/content/Context;", "source", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "getIntent", "Landroid/content/Intent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, ForeignTaxSource source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            context.startActivity(getIntent(context, source));
        }

        private final Intent getIntent(Context context, ForeignTaxSource source) {
            Intent putExtra = new Intent(context, (Class<?>) ForeignTaxFormActivity.class).putExtra(ForeignTaxFormActivity.PARAM_SOURCE, source.getKey());
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            return putExtra;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(904985713, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$7$lambda$6;
                onCreate$lambda$7$lambda$6 = ForeignTaxFormActivity.onCreate$lambda$7$lambda$6(ForeignTaxFormActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$7$lambda$6;
            }
        }));
        frameLayout.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$7$lambda$6(final ForeignTaxFormActivity foreignTaxFormActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1738L548,44@1723L563:ForeignTaxFormActivity.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(904985713, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity.onCreate.<anonymous>.<anonymous> (ForeignTaxFormActivity.kt:44)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1322672779, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$7$lambda$6$lambda$5;
                    onCreate$lambda$7$lambda$6$lambda$5 = ForeignTaxFormActivity.onCreate$lambda$7$lambda$6$lambda$5(ForeignTaxFormActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$7$lambda$6$lambda$5(final ForeignTaxFormActivity foreignTaxFormActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@1780L484,45@1764L500:ForeignTaxFormActivity.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1322672779, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ForeignTaxFormActivity.kt:45)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1061285227, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$7$lambda$6$lambda$5$lambda$4;
                    onCreate$lambda$7$lambda$6$lambda$5$lambda$4 = ForeignTaxFormActivity.onCreate$lambda$7$lambda$6$lambda$5$lambda$4(ForeignTaxFormActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$7$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$7$lambda$6$lambda$5$lambda$4(final ForeignTaxFormActivity foreignTaxFormActivity, Composer composer, int i) {
        ForeignTaxSource foreignTaxSource;
        ComposerKt.sourceInformation(composer, "C48@2004L80,51@2128L80,46@1810L428:ForeignTaxFormActivity.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1061285227, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ForeignTaxFormActivity.kt:46)");
            }
            String stringExtra = foreignTaxFormActivity.getIntent().getStringExtra(PARAM_SOURCE);
            ForeignTaxSource[] values = ForeignTaxSource.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    foreignTaxSource = null;
                    break;
                }
                foreignTaxSource = values[i2];
                ForeignTaxSource foreignTaxSource2 = foreignTaxSource;
                if (stringExtra != null && StringsKt.equals(stringExtra, foreignTaxSource2.getKey(), true)) {
                    break;
                }
                i2++;
            }
            ForeignTaxSource foreignTaxSource3 = foreignTaxSource;
            if (foreignTaxSource3 == null) {
                foreignTaxSource3 = ForeignTaxSource.INVALID;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1987846747, "CC(remember):ForeignTaxFormActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(foreignTaxFormActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                        onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0 = ForeignTaxFormActivity.onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(ForeignTaxFormActivity.this);
                        return onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1987842779, "CC(remember):ForeignTaxFormActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(foreignTaxFormActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                        onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 = ForeignTaxFormActivity.onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(ForeignTaxFormActivity.this, ((Boolean) obj).booleanValue());
                        return onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ForeignTaxScreenKt.ForeignTaxScreen(foreignTaxSource3, function0, (Function1) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0(ForeignTaxFormActivity foreignTaxFormActivity) {
        foreignTaxFormActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(ForeignTaxFormActivity foreignTaxFormActivity, boolean z) {
        foreignTaxFormActivity.finish();
        return Unit.INSTANCE;
    }
}
