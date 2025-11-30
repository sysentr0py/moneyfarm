package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.WizardResourceImage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMGroupHeader.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u0003J\u0019\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00152\u0006\u0010!\u001a\u00020\r¢\u0006\u0002\u0010\"R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMGroupHeader;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "headerIcon", "Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "getHeaderIcon", "()Lcom/moneyfarm/sections/wizard/WizardResourceImage;", "headerStyle", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMGroupHeader$Style;", "getHeaderStyle", "()Lcom/moneyfarm/sections/wizard/viewmodels/components/VMGroupHeader$Style;", "markdownParams", "", "Lcom/moneyfarm/i18n/MfSParam;", "getMarkdownParams", "()[Lcom/moneyfarm/i18n/MfSParam;", "markdown", "getMarkdown", "()Ljava/lang/String;", "supportsProgress", "", "stepCounterValue", "getCustomAnimation", "Lcom/moneyfarm/ds/LottieAnimationParam;", "wizardResourceImage", "(Lcom/moneyfarm/sections/wizard/WizardResourceImage;)[Lcom/moneyfarm/ds/LottieAnimationParam;", "Companion", "Style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMGroupHeader extends VMComponent {
    private static final String ICON_PARAMS_KEY = "icon";
    private static final String STYLE_PARAMS_KEY = "style";
    public static final int $stable = 8;

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public boolean supportsProgress() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMGroupHeader(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
    }

    public final WizardResourceImage getHeaderIcon() {
        Object param = getParam(ICON_PARAMS_KEY);
        return getResourceImage(param instanceof String ? (String) param : null);
    }

    public final Style getHeaderStyle() {
        Object param = getParam(STYLE_PARAMS_KEY);
        Style style = null;
        String str = param instanceof String ? (String) param : null;
        Style[] values = Style.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Style style2 = values[i];
            Style style3 = style2;
            if (str != null && StringsKt.equals(str, style3.getKey(), true)) {
                style = style2;
                break;
            }
            i++;
        }
        Style style4 = style;
        return style4 == null ? Style.Default : style4;
    }

    private final MfSParam[] getMarkdownParams() {
        Object param = getParam("markdownParams");
        Map map = param instanceof Map ? (Map) param : null;
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            MfSParam mfSParam = ((key instanceof String) && (value instanceof String)) ? new MfSParam(new MfSParam.Key.Custom((String) key), (String) value) : null;
            if (mfSParam != null) {
                arrayList.add(mfSParam);
            }
        }
        return (MfSParam[]) arrayList.toArray(new MfSParam[0]);
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public String getMarkdown() {
        String smithers;
        MfSParam[] markdownParams = getMarkdownParams();
        return (markdownParams == null || (smithers = MfS.INSTANCE.smithers(getMarkdownKey(), (MfSParam[]) Arrays.copyOf(markdownParams, markdownParams.length))) == null) ? MfS.INSTANCE.smithers(getMarkdownKey(), new MfSParam[0]) : smithers;
    }

    public final String stepCounterValue() {
        int i;
        List<WizardBreadcrumb> breadcrumbs = getManager().getBreadcrumbs();
        if (breadcrumbs != null) {
            Iterator<WizardBreadcrumb> it = breadcrumbs.iterator();
            i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (Intrinsics.areEqual(it.next().getId(), getWizardFlowInfo().getFlowId())) {
                    break;
                }
                i++;
            }
        } else {
            i = 0;
        }
        int max = Math.max(i + 1, 1);
        MfS.Companion companion = MfS.INSTANCE;
        String m17697getWizardComponentGroupHeaderBreadcrumbCounterJxLJQgU = MfSSmithersKey.INSTANCE.m17697getWizardComponentGroupHeaderBreadcrumbCounterJxLJQgU();
        MfSParam[] mfSParamArr = new MfSParam[2];
        mfSParamArr[0] = new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, max);
        MfSParam.Key.Total total = MfSParam.Key.Total.INSTANCE;
        List<WizardBreadcrumb> breadcrumbs2 = getManager().getBreadcrumbs();
        mfSParamArr[1] = new MfSParam((MfSParam.Key) total, breadcrumbs2 != null ? breadcrumbs2.size() : 0);
        return companion.m12700smithersCeaDx_A(m17697getWizardComponentGroupHeaderBreadcrumbCounterJxLJQgU, mfSParamArr);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: VMGroupHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMGroupHeader$Style;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "BreadcrumbIntro", "Promotional", Profile.DEFAULT_PROFILE_NAME, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Style implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        private final String key;
        public static final Style BreadcrumbIntro = new Style("BreadcrumbIntro", 0, "breadcrumbIntro");
        public static final Style Promotional = new Style("Promotional", 1, "promotional");
        public static final Style Default = new Style(Profile.DEFAULT_PROFILE_NAME, 2, "default");

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{BreadcrumbIntro, Promotional, Default};
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        private Style(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final LottieAnimationParam[] getCustomAnimation(WizardResourceImage wizardResourceImage) {
        Intrinsics.checkNotNullParameter(wizardResourceImage, "wizardResourceImage");
        int resourceId = wizardResourceImage.getResourceId();
        if (resourceId == R.raw.ic_animated_confirmation) {
            return new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceOnFeedbackStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackInfoStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackInfoStrong)};
        }
        if (resourceId == R.raw.ic_animated_error) {
            return new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceOnFeedbackStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackNegativeStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackNegativeStrong)};
        }
        return resourceId == com.moneyfarm.R.raw.ic_animated_alert ? new LottieAnimationParam[]{new LottieAnimationParam(new KeyPath("Symbol", "Shape 1", "Stroke 1"), R.color.InterfaceOnFeedbackStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Fill 1"), R.color.InterfaceFeedbackWarningStrong), new LottieAnimationParam(new KeyPath("Background", "Shape 1", "Stroke 1"), R.color.InterfaceFeedbackWarningStrong)} : new LottieAnimationParam[0];
    }
}
