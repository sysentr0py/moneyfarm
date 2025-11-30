package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ConversationItemPreviewConversationConversationItemPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ConversationItemPreviewConversationConversationItemPreviewKt {
    public static final ComposableSingletons$ConversationItemPreviewConversationConversationItemPreviewKt INSTANCE = new ComposableSingletons$ConversationItemPreviewConversationConversationItemPreviewKt();

    /* renamed from: lambda$-128224508, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f167lambda$128224508 = ComposableLambdaKt.composableLambdaInstance(-128224508, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ConversationItemPreviewConversationConversationItemPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__128224508$lambda$0;
            lambda__128224508$lambda$0 = ComposableSingletons$ConversationItemPreviewConversationConversationItemPreviewKt.lambda__128224508$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__128224508$lambda$0;
        }
    });

    /* renamed from: getLambda$-128224508$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11534getLambda$128224508$designSystem_playStoreRelease() {
        return f167lambda$128224508;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__128224508$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@670L25:ConversationItemPreviewConversationConversationItemPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-128224508, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ConversationItemPreviewConversationConversationItemPreviewKt.lambda$-128224508.<anonymous> (ConversationItemPreviewConversationConversationItemPreview.kt:14)");
            }
            InboxConversationsKt.ConversationItemPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
