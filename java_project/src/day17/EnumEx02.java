package day17;

// 문서 상태 Enum
enum DocumentStatus{
	// 각자의 상수가 구현이 가능하다
	DRAFT{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 초안 상태입니다. 수정이 가능합니다.";
		}
		
	},IN_REVIEW{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 검토중입니다. 수정이 제한됩니다.";
		}
		
	},APPROVED{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 승인되었습니다. 변경 할 수 없습니다.";
		}
		
	},REJECTED{

		@Override
		public String getMessage() {
			// TODO Auto-generated method stub
			return "문서가 반려되었습니다. 다시 작성해주세요.";
		}
		
	};
	
	public abstract String getMessage();
}


public class EnumEx02 {

	public static void main(String[] args) {
		Doucument doc = new Doucument("기획안초안", DocumentStatus.DRAFT);
		doc.printStatus();
		
		doc.setStatus(DocumentStatus.APPROVED);
		doc.printStatus();
	}
}


// 문서 클래스
class Doucument{
	private String title;
	private DocumentStatus status;
	
	public Doucument(String title, DocumentStatus documentStatus) {
		this.title = title;
		this.status = documentStatus;
	}
	
	public void printStatus() {
		System.out.println("[" + title + "] 상태 : " + status);
		System.out.println("-> " + status.getMessage());
	}

	public void setStatus(DocumentStatus status) {
		this.status = status;
	}
	
}
