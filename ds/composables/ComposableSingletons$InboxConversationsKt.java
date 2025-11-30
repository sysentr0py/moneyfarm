package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: InboxConversations.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InboxConversationsKt {
    public static final ComposableSingletons$InboxConversationsKt INSTANCE = new ComposableSingletons$InboxConversationsKt();
    private static Function2<Composer, Integer, Unit> lambda$1743752732 = ComposableLambdaKt.composableLambdaInstance(1743752732, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InboxConversationsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1743752732$lambda$2;
            lambda_1743752732$lambda$2 = ComposableSingletons$InboxConversationsKt.lambda_1743752732$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1743752732$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1743752732$designSystem_playStoreRelease() {
        return lambda$1743752732;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1743752732$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C101@4032L2,95@3754L280:InboxConversations.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1743752732, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InboxConversationsKt.lambda$1743752732.<anonymous> (InboxConversations.kt:95)");
            }
            int i2 = R.drawable.restyling_icon_placeholder;
            ComposerKt.sourceInformationMarkerStart(composer, 709139230, "CC(remember):InboxConversations.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InboxConversationsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InboxConversationsKt.ConversationItem(true, i2, "12 Feb 2024, 6:43 PM", "Some long over simplified explanatory message", true, (Function0) rememberedValue, composer, 224646);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
