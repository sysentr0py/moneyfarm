package com.moneyfarm.sections.account.documents;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.Document;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.DocumentEntity;
import com.moneyfarm.domain.entities.user.DocumentEntityType;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.sections.account.documents.DocumentsUIModel;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: DocumentsViewModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bH\u0002J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bH\u0002J,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bH\u0002J,\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bH\u0002J?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b*\b\u0012\u0004\u0012\u00020\u00140\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e\"\u00020\u001fH\u0002¢\u0006\u0002\u0010 J1\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b*\b\u0012\u0004\u0012\u00020\u00180\u000b2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e\"\u00020\u001fH\u0002¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b*\b\u0012\u0004\u0012\u00020\u00140\u000bH\u0002J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsViewModel;", "Lcom/moneyfarm/MfViewModel;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "userRepository", "Lcom/moneyfarm/domain/repository/UserRepository;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/UserRepository;)V", "mDocumentsLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel;", "documentsLiveData", "Landroidx/lifecycle/LiveData;", "getDocumentsLiveData", "()Landroidx/lifecycle/LiveData;", "getDocuments", "", "getPipDocuments", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel$Document;", "documentsLegacy", "Lcom/moneyfarm/data/legacy/Document;", "documentsPublic", "Lcom/moneyfarm/domain/entities/user/DocumentEntity;", "getLifeInsuranceDocuments", "getAccountDocuments", "getAccountStatements", "addDocumentsFromPublicApi", "documentTypes", "", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "(Ljava/util/List;Ljava/util/List;[Lcom/moneyfarm/domain/entities/user/DocumentEntityType;)Ljava/util/List;", "mapDocumentUIModel", "(Ljava/util/List;[Lcom/moneyfarm/domain/entities/user/DocumentEntityType;)Ljava/util/List;", "sortByDateDesc", "document", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DocumentsViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final Datamanager datamanager;
    private final MutableLiveData<LiveDataResult<List<DocumentsUIModel>>> mDocumentsLiveData;
    private final UserRepository userRepository;

    public DocumentsViewModel(Datamanager datamanager, UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.datamanager = datamanager;
        this.userRepository = userRepository;
        this.mDocumentsLiveData = new MutableLiveData<>();
    }

    public final LiveData<LiveDataResult<List<DocumentsUIModel>>> getDocumentsLiveData() {
        return this.mDocumentsLiveData;
    }

    public final void getDocuments() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DocumentsViewModel$getDocuments$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DocumentsUIModel.Document> getPipDocuments(List<Document> documentsLegacy, List<DocumentEntity> documentsPublic) {
        ArrayList emptyList;
        if (documentsLegacy == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : documentsLegacy) {
                if (((Document) obj).getType() == Document.Type.PIP) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(mapDocumentUIModel((Document) it.next()));
            }
            emptyList = arrayList3;
        }
        return addDocumentsFromPublicApi(emptyList, documentsPublic, DocumentEntityType.PipCostSheetDocument.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DocumentsUIModel.Document> getLifeInsuranceDocuments(List<DocumentEntity> documentsPublic) {
        return addDocumentsFromPublicApi(CollectionsKt.emptyList(), documentsPublic, DocumentEntityType.LifeInsuranceInvestmentLifeProposal.INSTANCE, DocumentEntityType.LifeInsuranceContractKitMoneyfarm.INSTANCE, DocumentEntityType.LifeInsuranceContractKitProposal.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DocumentsUIModel.Document> getAccountDocuments(List<Document> documentsLegacy, List<DocumentEntity> documentsPublic) {
        ArrayList emptyList;
        if (documentsLegacy == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : documentsLegacy) {
                if (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Document.Type[]{Document.Type.AccountStatementIT, Document.Type.AccountStatementUK, Document.Type.CTV, Document.Type.ExPostStatement, Document.Type.PIP}), ((Document) obj).getType())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(mapDocumentUIModel((Document) it.next()));
            }
            emptyList = arrayList3;
        }
        return addDocumentsFromPublicApi(emptyList, documentsPublic, DocumentEntityType.ExAnteReport.INSTANCE, DocumentEntityType.ExAnteSuitabilityAssessmentReport.INSTANCE, DocumentEntityType.ExAnteSuitabilityAndCostsAssessmentReport.INSTANCE, DocumentEntityType.SippV2KeyFeatures.INSTANCE, DocumentEntityType.SippV2PreSaleIllustration.INSTANCE, DocumentEntityType.SippV2WelcomePack.INSTANCE, DocumentEntityType.SippV2DisclosureIllustration.INSTANCE, DocumentEntityType.SippV2PostSaleTransferIllustration.INSTANCE, DocumentEntityType.W8BenReport.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DocumentsUIModel.Document> getAccountStatements(List<Document> documentsLegacy, List<DocumentEntity> documentsPublic) {
        ArrayList emptyList;
        if (documentsLegacy == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : documentsLegacy) {
                if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Document.Type[]{Document.Type.AccountStatementIT, Document.Type.AccountStatementUK, Document.Type.CTV, Document.Type.ExPostStatement}), ((Document) obj).getType())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(mapDocumentUIModel((Document) it.next()));
            }
            emptyList = arrayList3;
        }
        return addDocumentsFromPublicApi(emptyList, documentsPublic, DocumentEntityType.JisaApplicationForm.INSTANCE);
    }

    private final List<DocumentsUIModel.Document> addDocumentsFromPublicApi(List<DocumentsUIModel.Document> list, List<DocumentEntity> list2, DocumentEntityType... documentEntityTypeArr) {
        List<DocumentsUIModel.Document> list3 = list;
        ArrayList arrayList = new ArrayList();
        for (DocumentEntityType documentEntityType : documentEntityTypeArr) {
            CollectionsKt.addAll(arrayList, mapDocumentUIModel(list2, documentEntityType));
        }
        return sortByDateDesc(CollectionsKt.plus((Collection) list3, (Iterable) arrayList));
    }

    private final List<DocumentsUIModel.Document> mapDocumentUIModel(List<DocumentEntity> list, DocumentEntityType... documentEntityTypeArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (ArraysKt.contains(documentEntityTypeArr, ((DocumentEntity) obj).getDocumentType())) {
                arrayList.add(obj);
            }
        }
        ArrayList<DocumentEntity> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (DocumentEntity documentEntity : arrayList2) {
            arrayList3.add(new DocumentsUIModel.Document(documentEntity.getFilename(), documentEntity.getFilename(), "", documentEntity.getCreationDate(), "v0/documents/" + documentEntity.getId() + "/file"));
        }
        return arrayList3;
    }

    private final List<DocumentsUIModel.Document> sortByDateDesc(List<DocumentsUIModel.Document> list) {
        return CollectionsKt.sortedWith(list, new Comparator() { // from class: com.moneyfarm.sections.account.documents.DocumentsViewModel$sortByDateDesc$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((DocumentsUIModel.Document) t2).getDate(), ((DocumentsUIModel.Document) t).getDate());
            }
        });
    }

    private final DocumentsUIModel.Document mapDocumentUIModel(Document document) {
        return new DocumentsUIModel.Document(getReadableAddress.getLabel(document), getReadableAddress.getFilename(document), document.getPeriodLabel(), document.getCreationDate(), document.getUrl());
    }
}
