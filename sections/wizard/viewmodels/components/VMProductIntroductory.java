package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.WizardResourceImage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMProductIntroductory.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMProductIntroductory;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "initValidator", "Lkotlin/Function0;", "", "getAttributes", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMProductIntroductory$Attribute;", "Attribute", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMProductIntroductory extends VMComponent {
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0() {
        return true;
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMProductIntroductory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMProductIntroductory.initValidator$lambda$0();
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMProductIntroductory(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        setValidator(initValidator());
    }

    /* compiled from: VMProductIntroductory.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0015HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMProductIntroductory$Attribute;", "", "mTitle", "", "mDescription", "mIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMTitle$annotations", "()V", "getMTitle", "()Ljava/lang/String;", "getMDescription$annotations", "getMDescription", "getMIcon$annotations", "getMIcon", "title", "getTitle", "description", "getDescription", "icon", "", "getIcon", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Attribute {
        public static final int $stable = 0;
        private final String mDescription;
        private final String mIcon;
        private final String mTitle;

        public static /* synthetic */ Attribute copy$default(Attribute attribute, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attribute.mTitle;
            }
            if ((i & 2) != 0) {
                str2 = attribute.mDescription;
            }
            if ((i & 4) != 0) {
                str3 = attribute.mIcon;
            }
            return attribute.copy(str, str2, str3);
        }

        public static /* synthetic */ void getMDescription$annotations() {
        }

        public static /* synthetic */ void getMIcon$annotations() {
        }

        public static /* synthetic */ void getMTitle$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getMTitle() {
            return this.mTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMDescription() {
            return this.mDescription;
        }

        /* renamed from: component3, reason: from getter */
        public final String getMIcon() {
            return this.mIcon;
        }

        public final Attribute copy(String mTitle, String mDescription, String mIcon) {
            return new Attribute(mTitle, mDescription, mIcon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attribute)) {
                return false;
            }
            Attribute attribute = (Attribute) other;
            return Intrinsics.areEqual(this.mTitle, attribute.mTitle) && Intrinsics.areEqual(this.mDescription, attribute.mDescription) && Intrinsics.areEqual(this.mIcon, attribute.mIcon);
        }

        public int hashCode() {
            String str = this.mTitle;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.mDescription;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mIcon;
            return hashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Attribute(mTitle=" + this.mTitle + ", mDescription=" + this.mDescription + ", mIcon=" + this.mIcon + ")";
        }

        public Attribute(String str, String str2, String str3) {
            this.mTitle = str;
            this.mDescription = str2;
            this.mIcon = str3;
        }

        public final String getMDescription() {
            return this.mDescription;
        }

        public final String getMIcon() {
            return this.mIcon;
        }

        public final String getMTitle() {
            return this.mTitle;
        }

        public final String getTitle() {
            return MfS.INSTANCE.smithers(this.mTitle, new MfSParam[0]);
        }

        public final String getDescription() {
            return MfS.INSTANCE.smithers(this.mDescription, new MfSParam[0]);
        }

        public final int getIcon() {
            WizardResourceImage wizardResourceImage;
            String str = this.mIcon;
            WizardResourceImage[] values = WizardResourceImage.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    wizardResourceImage = null;
                    break;
                }
                wizardResourceImage = values[i];
                WizardResourceImage wizardResourceImage2 = wizardResourceImage;
                if (str != null && StringsKt.equals(str, wizardResourceImage2.getKey(), true)) {
                    break;
                }
                i++;
            }
            WizardResourceImage wizardResourceImage3 = wizardResourceImage;
            if (wizardResourceImage3 != null) {
                return wizardResourceImage3.getResourceId();
            }
            return 0;
        }
    }

    public final List<Attribute> getAttributes() {
        Attribute attribute;
        Object param = getParam("attributes");
        List list = param instanceof List ? (List) param : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                Object obj2 = map.get("title");
                String str = obj2 instanceof String ? (String) obj2 : null;
                Object obj3 = map.get("description");
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get("icon");
                attribute = new Attribute(str, str2, obj4 instanceof String ? (String) obj4 : null);
            } else {
                attribute = null;
            }
            if (attribute != null) {
                arrayList.add(attribute);
            }
        }
        return arrayList;
    }
}
