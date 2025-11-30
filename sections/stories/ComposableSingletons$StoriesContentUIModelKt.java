package com.moneyfarm.sections.stories;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.stories.customcontent.EsgListKt;
import com.moneyfarm.sections.stories.customcontent.ListItemData;
import com.moneyfarm.sections.stories.customcontent.StoryScoreBoxKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: StoriesContentUIModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$StoriesContentUIModelKt {
    public static final ComposableSingletons$StoriesContentUIModelKt INSTANCE = new ComposableSingletons$StoriesContentUIModelKt();
    private static Function2<Composer, Integer, Unit> lambda$691953269 = ComposableLambdaKt.composableLambdaInstance(691953269, false, new Function2() { // from class: com.moneyfarm.sections.stories.ComposableSingletons$StoriesContentUIModelKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_691953269$lambda$0;
            lambda_691953269$lambda$0 = ComposableSingletons$StoriesContentUIModelKt.lambda_691953269$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_691953269$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1883575418 = ComposableLambdaKt.composableLambdaInstance(1883575418, false, new Function2() { // from class: com.moneyfarm.sections.stories.ComposableSingletons$StoriesContentUIModelKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1883575418$lambda$1;
            lambda_1883575418$lambda$1 = ComposableSingletons$StoriesContentUIModelKt.lambda_1883575418$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1883575418$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1386824862 = ComposableLambdaKt.composableLambdaInstance(1386824862, false, new Function2() { // from class: com.moneyfarm.sections.stories.ComposableSingletons$StoriesContentUIModelKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1386824862$lambda$2;
            lambda_1386824862$lambda$2 = ComposableSingletons$StoriesContentUIModelKt.lambda_1386824862$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1386824862$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1386824862$app_playStoreRelease() {
        return lambda$1386824862;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1883575418$app_playStoreRelease() {
        return lambda$1883575418;
    }

    public final Function2<Composer, Integer, Unit> getLambda$691953269$app_playStoreRelease() {
        return lambda$691953269;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_691953269$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@6836L1039:StoriesContentUIModel.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(691953269, i, -1, "com.moneyfarm.sections.stories.ComposableSingletons$StoriesContentUIModelKt.lambda$691953269.<anonymous> (StoriesContentUIModel.kt:129)");
            }
            EsgListKt.EsgList(CollectionsKt.listOf((Object[]) new ListItemData[]{new ListItemData(R.drawable.ic_story_esg_list_item_1, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17148getStoryEsgStep3ListItem1JxLJQgU(), new MfSParam[0])), new ListItemData(R.drawable.ic_story_esg_list_item_2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17149getStoryEsgStep3ListItem2JxLJQgU(), new MfSParam[0])), new ListItemData(R.drawable.ic_story_esg_list_item_3, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17150getStoryEsgStep3ListItem3JxLJQgU(), new MfSParam[0]))}), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1883575418$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C190@10598L6,187@10375L584:StoriesContentUIModel.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1883575418, i, -1, "com.moneyfarm.sections.stories.ComposableSingletons$StoriesContentUIModelKt.lambda$1883575418.<anonymous> (StoriesContentUIModel.kt:187)");
            }
            StoryScoreBoxKt.m20915StoryScoreBoxoC9nPe0(HugeIcons.INSTANCE.getIcon("coins-01"), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getFeature().getEsg().m12497getRegular0d7_KjU(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17168getStoryEsgStep8InfoBoxTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17169getStoryEsgStep8InfoBoxTitleScoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17167getStoryEsgStep8InfoBoxDescriptionJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), null, composer, HugeIcons.$stable, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1386824862$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C284@15581L6,281@15370L559:StoriesContentUIModel.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1386824862, i, -1, "com.moneyfarm.sections.stories.ComposableSingletons$StoriesContentUIModelKt.lambda$1386824862.<anonymous> (StoriesContentUIModel.kt:281)");
            }
            StoryScoreBoxKt.m20915StoryScoreBoxoC9nPe0(HugeIcons.INSTANCE.getIcon("coins-01"), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getFeature().getEsg().m12497getRegular0d7_KjU(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17199getStoryJisaStep5InfoBoxTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17200getStoryJisaStep5InfoBoxTitleScoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17198getStoryJisaStep5InfoBoxDescriptionJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), null, composer, HugeIcons.$stable, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
