package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.salesforce.marketingcloud.config.a;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VMMultiDocumentReader.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMMultiDocumentReader;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;)V", "documents", "", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMMultiDocumentReader$DocumentEntry;", "getDocuments", "()Ljava/util/List;", "DocumentEntry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMMultiDocumentReader extends VMComponent {
    public static final int $stable = 8;
    private final List<DocumentEntry> documents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VMMultiDocumentReader(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        ArrayList emptyList;
        DocumentEntry documentEntry;
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Object param = getParam("documents");
        List list = param instanceof List ? (List) param : null;
        if (list == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Map map = obj instanceof Map ? (Map) obj : null;
                if (map != null) {
                    Object obj2 = map.get("title");
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str != null) {
                        str = StringsKt.isBlank(str) ? null : str;
                        if (str != null) {
                            Object obj3 = map.get(a.j);
                            String str2 = obj3 instanceof String ? (String) obj3 : null;
                            if (str2 != null) {
                                str2 = StringsKt.isBlank(str2) ? null : str2;
                                if (str2 != null) {
                                    Object obj4 = map.get("filename");
                                    String str3 = obj4 instanceof String ? (String) obj4 : null;
                                    documentEntry = new DocumentEntry(str, str2, str3 == null ? "" : str3);
                                    if (documentEntry == null) {
                                        arrayList.add(documentEntry);
                                    }
                                }
                            }
                        }
                    }
                }
                documentEntry = null;
                if (documentEntry == null) {
                }
            }
            emptyList = arrayList;
        }
        this.documents = emptyList;
    }

    /* compiled from: VMMultiDocumentReader.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMMultiDocumentReader$DocumentEntry;", "", "labelKey", "", a.j, "filename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabelKey", "()Ljava/lang/String;", "getPath", "getFilename", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class DocumentEntry {
        public static final int $stable = 0;
        private final String filename;
        private final String labelKey;
        private final String path;

        public static /* synthetic */ DocumentEntry copy$default(DocumentEntry documentEntry, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = documentEntry.labelKey;
            }
            if ((i & 2) != 0) {
                str2 = documentEntry.path;
            }
            if ((i & 4) != 0) {
                str3 = documentEntry.filename;
            }
            return documentEntry.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabelKey() {
            return this.labelKey;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* renamed from: component3, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }

        public final DocumentEntry copy(String labelKey, String path, String filename) {
            Intrinsics.checkNotNullParameter(labelKey, "labelKey");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(filename, "filename");
            return new DocumentEntry(labelKey, path, filename);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DocumentEntry)) {
                return false;
            }
            DocumentEntry documentEntry = (DocumentEntry) other;
            return Intrinsics.areEqual(this.labelKey, documentEntry.labelKey) && Intrinsics.areEqual(this.path, documentEntry.path) && Intrinsics.areEqual(this.filename, documentEntry.filename);
        }

        public int hashCode() {
            return (((this.labelKey.hashCode() * 31) + this.path.hashCode()) * 31) + this.filename.hashCode();
        }

        public String toString() {
            return "DocumentEntry(labelKey=" + this.labelKey + ", path=" + this.path + ", filename=" + this.filename + ")";
        }

        public DocumentEntry(String labelKey, String path, String filename) {
            Intrinsics.checkNotNullParameter(labelKey, "labelKey");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(filename, "filename");
            this.labelKey = labelKey;
            this.path = path;
            this.filename = filename;
        }

        public final String getFilename() {
            return this.filename;
        }

        public final String getLabelKey() {
            return this.labelKey;
        }

        public final String getPath() {
            return this.path;
        }
    }

    public final List<DocumentEntry> getDocuments() {
        return this.documents;
    }
}
